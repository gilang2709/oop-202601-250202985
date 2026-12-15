package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

public class DendaProgresif implements AturanDenda {

    /** Jumlah hari yang masih dikenai tarif flat. */
    static final int BATAS_HARI_NORMAL = 7;

    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        if (aset == null) {
            throw new IllegalArgumentException("aset tidak boleh null");
        }
        long flat = aset.hitungDenda(hariTerlambat); // sekaligus menolak hari negatif
        int hariLewatBatas = Math.max(0, hariTerlambat - BATAS_HARI_NORMAL);
        return flat + hariLewatBatas * aset.hitungDenda(1);
    }
}