package aplikasi.perpajakan.Model;

import java.util.Locale;
import java.util.Objects;

public class Wilayah {
    private String kodeWilayah;
    private String namaSamsat;
    private String kabupatenKota;
    private byte statusAktif;

    // Buat Input Data Baru Di Database
    public Wilayah(String kodeWilayah, String namaSamsat, String kabupatenKota) {
        setKodeWilayah(kodeWilayah);
        setNamaSamsat(namaSamsat);
        setKabupatenKota(kabupatenKota);
        setStatusAktif((byte) 1);
    }

    // Buat Membaca Data Lama Dan Baru Di Database
    public Wilayah(String kodeWilayah, String namaSamsat, String kabupatenKota, byte statusAktif) {
        setKodeWilayah(kodeWilayah);
        setNamaSamsat(namaSamsat);
        setKabupatenKota(kabupatenKota);
        setStatusAktif(statusAktif);
    }

    public String getKodeWilayah() {
        return kodeWilayah;
    }

    public String getNamaSamsat() {
        return namaSamsat;
    }

    public String getKabupatenKota() {
        return kabupatenKota;
    }

    public byte getStatusAktif() {
        return statusAktif;
    }

    public void setKodeWilayah(String kodeWilayah) {
        if (kodeWilayah == null || kodeWilayah.isBlank()) {
            throw new IllegalArgumentException("Kode Wilayah Tidak Boleh Kosong!");
        }

        String nilai = kodeWilayah.trim();

        if (!nilai.matches("[A-Za-z0-9]{1,20}")) {
            throw new IllegalArgumentException("Kode Wilayah Hanya Boleh Huruf Atau Angka Maksimal 20 Karakter!");
        }

        this.kodeWilayah = nilai.toUpperCase(Locale.ROOT);
    }

    public void setNamaSamsat(String namaSamsat) {
        if (namaSamsat == null || namaSamsat.isBlank() || namaSamsat.trim().length() > 100) {
            throw new IllegalArgumentException("Nama Samsat Tidak Boleh Kosong, Maksimal 100 Karakter!");
        }

        this.namaSamsat = namaSamsat.trim();
    }

    public void setKabupatenKota(String kabupatenKota) {
        if (kabupatenKota == null || kabupatenKota.isBlank() || kabupatenKota.trim().length() > 80) {
            throw new IllegalArgumentException("Kabupaten Kota Tidak Boleh Kosong, Maksimal 80 Karakter!");
        }

        this.kabupatenKota = kabupatenKota.trim();
    }

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
    }

    @Override
    public String toString() {
        return kodeWilayah + " - " + namaSamsat + " (" + kabupatenKota + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Wilayah other))
            return false;
        return Objects.equals(kodeWilayah, other.kodeWilayah);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kodeWilayah);
    }
}
