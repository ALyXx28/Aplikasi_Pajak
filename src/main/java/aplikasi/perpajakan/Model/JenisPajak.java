package aplikasi.perpajakan.Model;

import java.util.Locale;
import java.util.Objects;

public class JenisPajak {
    private String kodeJenis;
    private String namaJp;
    private String deskripsi;
    private byte statusAktif;

    // Buat Input Data Baru Di Database
    public JenisPajak(String kodeJenis, String namaJp, String deskripsi) {
        setKodeJenis(kodeJenis);
        setNamaJp(namaJp);
        setDeskripsi(deskripsi);
        setStatusAktif((byte) 1);
    }

    // Buat Membaca Data Lama Dan Baru Di Database
    public JenisPajak(String kodeJenis, String namaJp, String deskripsi, byte statusAktif) {
        setKodeJenis(kodeJenis);
        setNamaJp(namaJp);
        setDeskripsi(deskripsi);
        setStatusAktif(statusAktif);
    }

    public String getKodeJenis() {
        return kodeJenis;
    }

    public String getNamaJp() {
        return namaJp;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public byte getStatusAktif() {
        return statusAktif;
    }

    public void setKodeJenis(String kodeJenis) {
        if (kodeJenis == null || kodeJenis.isBlank()) {
            throw new IllegalArgumentException("Kode Jenis Tidak Boleh Kosong!");
        }

        if (!kodeJenis.trim().matches("[A-Za-z0-9]{1,15}")) {
            throw new IllegalArgumentException("Kode Jenis Hanya Huruf Atau Angka Maksimal 15 Karakter!");
        }

        this.kodeJenis = kodeJenis.trim().toUpperCase(Locale.ROOT);
    }

    public void setNamaJp(String namaJp) {
        if (namaJp == null || namaJp.isBlank() || namaJp.trim().length() > 100) {
            throw new IllegalArgumentException("Nama Jp Tidak Boleh Kosong, Maksimal 100 Karakter!");
        }

        this.namaJp = namaJp.trim();
    }

    public void setDeskripsi(String deskripsi) {
        if (deskripsi == null || deskripsi.isBlank()) {
            this.deskripsi = null;
        } else {
            this.deskripsi = deskripsi.trim();
        }

    }

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
    }

    @Override
    public String toString() {
        return kodeJenis + " - " + namaJp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof JenisPajak other))
            return false;
        return Objects.equals(kodeJenis, other.kodeJenis);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kodeJenis);
    }
}
