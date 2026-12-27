package aplikasi.perpajakan.Model;

import java.util.Locale;
import java.util.Objects;

public class MetodePembayaran {
    private String kodeMetode;
    private String namaMetode;
    private String keterangan;
    private byte statusAktif;

    // Buat Input Data Baru Di Database
    public MetodePembayaran(String kodeMetode, String namaMetode, String keterangan) {
        setKodeMetode(kodeMetode);
        setNamaMetode(namaMetode);
        setKeterangan(keterangan);
        setStatusAktif((byte) 1);
    }

    // Buat Membaca Data Lama Dan Baru Di Database
    public MetodePembayaran(String kodeMetode, String namaMetode, String keterangan, byte statusAktif) {
        setKodeMetode(kodeMetode);
        setNamaMetode(namaMetode);
        setKeterangan(keterangan);
        setStatusAktif(statusAktif);
    }

    public String getKodeMetode() {
        return kodeMetode;
    }

    public String getNamaMetode() {
        return namaMetode;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public byte getStatusAktif() {
        return statusAktif;
    }

    public void setKodeMetode(String kodeMetode) {
        if (kodeMetode == null || kodeMetode.isBlank()) {
            throw new IllegalArgumentException("Kode Metode Tidak Boleh Kosong!");
        }

        if (!kodeMetode.trim().matches("[A-Za-z0-9]{1,15}")) {
            throw new IllegalArgumentException("Kode Metode Hanya Huruf Atau Angka Maksimal 15 Karakter!");
        }

        this.kodeMetode = kodeMetode.trim().toUpperCase(Locale.ROOT);
    }

    public void setNamaMetode(String namaMetode) {
        if (namaMetode == null || namaMetode.isBlank() || namaMetode.trim().length() > 60) {
            throw new IllegalArgumentException("Nama Metode Tidak Boleh Kosong, Maksimal 60 Karakter!");
        }

        this.namaMetode = namaMetode.trim();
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

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
    }

    @Override
    public String toString() {
        return kodeMetode + " - " + namaMetode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof MetodePembayaran other))
            return false;
        return Objects.equals(kodeMetode, other.kodeMetode);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kodeMetode);
    }
}
