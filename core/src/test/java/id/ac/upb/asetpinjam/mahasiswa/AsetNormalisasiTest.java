package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.model.Ruang;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** Tes keputusan A-08: spasi di awal dan akhir kode dibuang, huruf besar-kecil tidak diubah. */
@Tag("week2")
class AsetNormalisasiTest {

    @Test
    void kodeDiTrimTapiHurufTidakDiubah() {
        Ruang aset = new Ruang("  r-01 ", "Aula", 10);
        assertThat(aset.getKode()).isEqualTo("r-01");
    }
}