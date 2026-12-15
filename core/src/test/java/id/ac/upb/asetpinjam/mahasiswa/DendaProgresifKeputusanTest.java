package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.model.Ruang;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Tes keputusan A-09: tujuh hari pertama flat, hari berikutnya tarif dua kali lipat. */
@Tag("week5")
class DendaProgresifKeputusanTest {

    private final Ruang ruang = TestSupport.ruang("R-1");
    private final DendaFlat flat = new DendaFlat();
    private final DendaProgresif progresif = new DendaProgresif();

    @Test
    void hariKeTujuhSamaDenganFlat() {
        assertThat(progresif.hitung(ruang, 7)).isEqualTo(flat.hitung(ruang, 7));
    }

    @Test
    void hariKeDelapanLebihMahalDariFlat() {
        assertThat(progresif.hitung(ruang, 8)).isGreaterThan(flat.hitung(ruang, 8));
    }

    @Test
    void hariSetelahBatasDikenaiTarifGanda() {
        assertThat(progresif.hitung(ruang, 8)).isEqualTo(flat.hitung(ruang, 8) + ruang.hitungDenda(1));
    }

    @Test
    void nolHariBerartiNolDenda() {
        assertThat(progresif.hitung(ruang, 0)).isZero();
    }
}