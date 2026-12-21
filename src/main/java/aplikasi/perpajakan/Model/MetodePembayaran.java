package aplikasi.perpajakan.Model;

import java.util.Objects;

public class MetodePembayaran {
    private String kode_metode;
    private String nama_metode;
    private String keterangan;
    private byte status_aktif;

    public MetodePembayaran(String kode_metode, String nama_metode, String keterangan, byte status_aktif) {
        setKodeMetode(kode_metode);
        setNamaMetode(nama_metode);
        setKeterangan(keterangan);
        setStatusAktif(status_aktif);
    }

    public String getKodeMetode() {
        return kode_metode;
    }

    public String getNamaMetode() {
        return nama_metode;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public byte getStatusAktif() {
        return status_aktif;
    }

    public void setKodeMetode(String kode_metode) {
        if (kode_metode == null || kode_metode.isBlank()) {
            throw new IllegalArgumentException("Kode Metode Tidak Boleh Kosong!");
        }

        if (!kode_metode.trim().matches("[A-Za-z0-9]{1,15}")) {
            throw new IllegalArgumentException("Kode Metode Hanya Huruf Atau Angka Maksimal Karakter 15!");
        }

        this.kode_metode = kode_metode.trim();
    }

    public void setNamaMetode(String nama_metode) {
        if (nama_metode == null || nama_metode.isBlank() || nama_metode.trim().length() > 60) {
            throw new IllegalArgumentException("Nama Metode Tidak Boleh Kosong, Maksimal 60 Karakter!");
        }

        this.nama_metode = nama_metode.trim();
    }

    public void setKeterangan(String keterangan) {

        if (keterangan == null || keterangan.isBlank()) {
            this.keterangan = null;
            return;
        }

        String nilai = keterangan.trim();

        if (nilai.length() > 150) {
            throw new IllegalArgumentException("Keterangan Maksimal 150 Karakter!");
        }

        this.keterangan = nilai;
    }

    public void setStatusAktif(byte status_aktif) {
        if (status_aktif != 0 && status_aktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.status_aktif = status_aktif;
    }

    @Override
    public String toString() {
        return kode_metode + " - " + nama_metode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof MetodePembayaran other))
            return false;
        return Objects.equals(kode_metode, other.kode_metode);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kode_metode);
    }
}
