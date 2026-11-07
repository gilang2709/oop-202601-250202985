package id.ac.upb.asetpinjam.katalog;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

/** Katalog aset di memori. tambah() dan semua() DISEDIAKAN; Anda mengerjakan dua overload cari() (minggu 4). */
public class KatalogAset {

    private final List<Aset> daftar = new ArrayList<>();

    public void tambah(Aset aset) {
        daftar.add(aset);
    }

    public List<Aset> semua() {
        return List.copyOf(daftar);
    }

        /** TODO minggu 4: aset yang namanya memuat kata (tanpa membedakan huruf besar/kecil). */
    public List<Aset> cari(String kata) {
        return saring(kata, aset -> true);
    }

    /** TODO minggu 4: seperti cari(kata) tetapi hanya untuk jenis yang diminta (overloading). */
    public List<Aset> cari(String kata, JenisAset jenis) {
        if (jenis == null) {
            throw new IllegalArgumentException("jenis tidak boleh null");
        }
        return saring(kata, aset -> aset.getJenis() == jenis);
    }

    /** Logika bersama kedua overload: cocokkan nama, lalu terapkan syarat tambahan. */
    private List<Aset> saring(String kata, Predicate<Aset> syarat) {
        if (kata == null) {
            throw new IllegalArgumentException("kata tidak boleh null");
        }
        String kunci = kata.toLowerCase(Locale.ROOT);
        return daftar.stream()
                .filter(aset -> aset.getNama().toLowerCase(Locale.ROOT).contains(kunci))
                .filter(syarat)
                .toList();
    }
}