package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Tes keputusan saya untuk JadwalPeminjaman: A-01 (batas bentrok) dan A-07 (status yang menempati jadwal). */
@Tag("week7")
class JadwalKeputusanTest {

    private JadwalPeminjaman jadwal;

    @BeforeEach
    void siapkan() {
        jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
    }

    @Test
    void mulaiSamaDenganSelesaiTidakBentrok() {
        jadwal.tambah(pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 11, 13));
        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void rentangSamaPersisBentrok() {
        jadwal.tambah(pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11));
        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    @Test
    void tumpangTindihSatuMenitBentrok() {
        jadwal.tambah(pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11));
        Peminjaman baru = new Peminjaman("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"),
                TestSupport.jam(11).minusMinutes(1), TestSupport.jam(12));
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    @Test
    void peminjamanDitolakTidakMenempatiJadwal() {
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        lama.setStatusDariPenyimpanan(StatusPeminjaman.DITOLAK);
        jadwal.tambah(lama);
        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void peminjamanDibatalkanTidakMenempatiJadwal() {
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        lama.setStatusDariPenyimpanan(StatusPeminjaman.DIBATALKAN);
        jadwal.tambah(lama);
        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void peminjamanDisetujuiMenempatiJadwal() {
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        lama.setStatusDariPenyimpanan(StatusPeminjaman.DISETUJUI);
        jadwal.tambah(lama);
        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12);
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    @Test
    void semuaUrutMulaiTidakMengubahDaftarAsli() {
        var p = TestSupport.peminjam("P1");
        jadwal.tambah(pinjam("c", p, TestSupport.ruang("R-1"), 15, 16));
        jadwal.tambah(pinjam("a", p, TestSupport.ruang("R-1"), 8, 9));
        jadwal.semuaUrutMulai();
        assertThat(jadwal.perAset().get("R-1")).extracting(Peminjaman::getId).containsExactly("c", "a");
    }

    @Test
    void hapusIdYangTidakAdaMengembalikanFalseDanDaftarUtuh() {
        jadwal.tambah(pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 8, 9));
        assertThat(jadwal.hapus("tidak-ada")).isFalse();
        assertThat(jadwal.semuaUrutMulai()).hasSize(1);
    }
}