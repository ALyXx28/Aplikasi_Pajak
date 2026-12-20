package aplikasi.perpajakan.Model;

import java.util.Objects;

public class Wilayah {
    private String kode_wilayah;
    private String nama_samsat;
    private String kabupaten_kota;
    private byte status_aktif;

    public Wilayah(String kode_wilayah, String nama_samsat, String kabupaten_kota, byte status_aktif) {
        setKodeWilayah(kode_wilayah);
        setNamaSamsat(nama_samsat);
        setKabupatenKota(kabupaten_kota);
        setStatusAktif(status_aktif);
    }

    public String getKodeWilayah() {
        return kode_wilayah;
    }

    public String getNamaSamsat() {
        return nama_samsat;
    }

    public String getKabupatenKota() {
        return kabupaten_kota;
    }

    public byte getStatusAktif() {
        return status_aktif;
    }

    public void setKodeWilayah(String kode_wilayah) {
        if (kode_wilayah == null || kode_wilayah.isBlank()) {
            throw new IllegalArgumentException("Kode Wilayah Tidak Boleh Kosong!");
        }

        String nilai = kode_wilayah.trim();

        if (!nilai.trim().matches("[A-Za-z0-9]{1,20}")) {
            throw new IllegalArgumentException("Kode Wilayah Hanya Boleh Huruf Atau Angka Maksimal Karakter 20!");
        }

        this.kode_wilayah = nilai;
    }

    public void setNamaSamsat(String nama_samsat) {
        if (nama_samsat == null || nama_samsat.isBlank() || nama_samsat.trim().length() > 100) {
            throw new IllegalArgumentException("Nama Samsat Tidak Boleh Kosong, Maksimal 100 Karakter!");
        }

        this.nama_samsat = nama_samsat.trim();
    }

    public void setKabupatenKota(String kabupaten_kota) {
        if (kabupaten_kota == null || kabupaten_kota.isBlank() || kabupaten_kota.trim().length() > 80) {
            throw new IllegalArgumentException("Kabupaten Kota Tidak Boleh Kosong, Makasimal 80 Katakter!");
        }

        this.kabupaten_kota = kabupaten_kota.trim();
    }

    public void setStatusAktif(byte status_aktif) {
        if (status_aktif != 0 && status_aktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.status_aktif = status_aktif;
    }

    @Override
    public String toString() {
        return kode_wilayah + " - " + nama_samsat + " (" + kabupaten_kota + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Wilayah other))
            return false;
        return Objects.equals(kode_wilayah, other.kode_wilayah);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kode_wilayah);
    }
}
