package aplikasi.perpajakan.Model;

import java.util.Locale;
import java.util.Objects;

public class ObjekPajak {
    private String noPolisi;
    private WajibPajak npwpNik;
    private JenisPajak kodeJenis;
    private Wilayah kodeWilayah;
    private Njkb idNjkb;
    private String noRangka;
    private String noMesin;
    private String warna;
    private int kepemilikanKe;
    private String statusObjek;

    // Untuk Input Data Baru Di Database
    public ObjekPajak(String noPolisi, WajibPajak npwpNik, JenisPajak kodeJenis, Wilayah kodeWilayah, Njkb idNjkb,
            String noRangka, String noMesin, String warna) {
        setNoPolisi(noPolisi);
        setWajibPajak(npwpNik);
        setJenisPajak(kodeJenis);
        setWilayah(kodeWilayah);
        setNjkb(idNjkb);
        setNoRangka(noRangka);
        setNoMesin(noMesin);
        setWarna(warna);
        setKepemilikanKe(1);
        setStatusObjek("AKTIF");
    }

    // Untuk Membaca Data Lama Dan Baru Di Database
    public ObjekPajak(String noPolisi, WajibPajak npwpNik, JenisPajak kodeJenis, Wilayah kodeWilayah, Njkb idNjkb,
            String noRangka, String noMesin, String warna, int kepemilikanKe, String statusObjek) {
        setNoPolisi(noPolisi);
        setWajibPajak(npwpNik);
        setJenisPajak(kodeJenis);
        setWilayah(kodeWilayah);
        setNjkb(idNjkb);
        setNoRangka(noRangka);
        setNoMesin(noMesin);
        setWarna(warna);
        setKepemilikanKe(kepemilikanKe);
        setStatusObjek(statusObjek);
    }

    public String getNoPolisi() {
        return noPolisi;
    }

    public WajibPajak getWajibPajak() {
        return npwpNik;
    }

    public JenisPajak getJenisPajak() {
        return kodeJenis;
    }

    public Wilayah getWilayah() {
        return kodeWilayah;
    }

    public Njkb getNjkb() {
        return idNjkb;
    }

    public String getNoRangka() {
        return noRangka;
    }

    public String getNoMesin() {
        return noMesin;
    }

    public String getWarna() {
        return warna;
    }

    public int getKepemilikanKe() {
        return kepemilikanKe;
    }

    public String getStatusObjek() {
        return statusObjek;
    }

    public void setNoPolisi(String noPolisi) {
        if (noPolisi == null || noPolisi.isBlank()) {
            throw new IllegalArgumentException(
                    "No Polisi Tidak Boleh Kosong, Hanya Boleh Huruf Atau Angka Maksimal 12 Karakter!");
        }

        String nilai = noPolisi.trim();

        if (!nilai.matches("[A-Za-z0-9]{1,12}")) {
            throw new IllegalArgumentException(
                    "No Polisi Tidak Boleh Kosong, Hanya Boleh Huruf Atau Angka Maksimal 12 Karakter!");
        }

        this.noPolisi = nilai.toUpperCase(Locale.ROOT);
    }

    public void setWajibPajak(WajibPajak npwpNik) {
        if (npwpNik == null) {
            throw new IllegalArgumentException("Npwp Nik Tidak Boleh Kosong!");
        }

        this.npwpNik = npwpNik;
    }

    public void setJenisPajak(JenisPajak kodeJenis) {
        if (kodeJenis == null) {
            throw new IllegalArgumentException("Kode Jenis Tidak Boleh Kosong!");
        }
        this.kodeJenis = kodeJenis;
    }

    public void setWilayah(Wilayah kodeWilayah) {
        if (kodeWilayah == null) {
            throw new IllegalArgumentException("Kode Wilayah Tidak Boleh Kosong!");
        }

        this.kodeWilayah = kodeWilayah;
    }

    public void setNjkb(Njkb idNjkb) {
        if (idNjkb == null) {
            throw new IllegalArgumentException("Id Njkb Tidak Boleh Kosong!");
        }

        this.idNjkb = idNjkb;
    }

    public void setNoRangka(String noRangka) {
        if (noRangka == null || !noRangka.trim().matches("[A-Za-z0-9]{1,30}")) {
            throw new IllegalArgumentException(
                    "No Rangka Tidak Boleh Kosong, Hanya Boleh Huruf Dan Angka Maksimal 30 Karakter!");
        }

        this.noRangka = noRangka.trim().toUpperCase(Locale.ROOT);
    }

    public void setNoMesin(String noMesin) {
        if (noMesin == null || !noMesin.trim().matches("[A-Za-z0-9]{1,30}")) {
            throw new IllegalArgumentException(
                    "No Mesin Tidak Boleh Kosong, Hanya Boleh Huruf Dan Angka Maksimal 30 Karakter!");
        }

        this.noMesin = noMesin.trim().toUpperCase(Locale.ROOT);
    }

    public void setWarna(String warna) {
        if (warna == null || warna.isBlank()) {
            this.warna = null;
            return;
        }

        String nilai = warna.trim();

        if (nilai.length() > 40 || !nilai.matches("[A-Za-z]+( [A-Za-z]+)*")) {
            throw new IllegalArgumentException(
                    "Warna Hanya Boleh Huruf Dan Spasi Maksimal 40 Karakter!");
        }

        this.warna = nilai;
    }

    public void setKepemilikanKe(int kepemilikanKe) {
        if (kepemilikanKe <= 0) {
            throw new IllegalArgumentException("Kepemilikan Harus Lebih Dari 0!");
        }

        this.kepemilikanKe = kepemilikanKe;
    }

    public void setStatusObjek(String objekPajak) {
        if (objekPajak == null || objekPajak.isBlank()) {
            throw new IllegalArgumentException("Objek Pajak Tidak Boleh Kosong!");
        }

        String nilai = objekPajak.trim().toUpperCase();

        if (!nilai.equals("AKTIF") && !nilai.equals("NONAKTIF") && !nilai.equals("DIJUAL") && !nilai.equals("HILANG")
                && !nilai.equals("BLOKIR") && !nilai.equals("HAPUS")) {
            throw new IllegalArgumentException(
                    "Objek Pajak Hanya Boleh AKTIF, NONAKTIF, DIJUAL, HILANG, BLOKIR, Atau HAPUS!");
        }

        this.statusObjek = nilai;
    }

    @Override
    public String toString() {
        return noPolisi + " - " + Objects.toString(warna, "Tanpa Warna") + " - " + statusObjek;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof ObjekPajak other))
            return false;
        return Objects.equals(noPolisi, other.noPolisi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(noPolisi);
    }
}
