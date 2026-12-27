package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Objects;

public class JenisKendaraan {
    private String kodeJk;
    private String namaJk;
    private BigDecimal bobot;
    private byte statusAktif;

    // Buat Input Data Baru Di Database
    public JenisKendaraan(String kodeJk, String namaJk) {
        setKodeJk(kodeJk);
        setNamaJk(namaJk);
        setBobot(new BigDecimal("1.000"));
        setStatusAktif((byte) 1);
    }

    // Buat Membaca Data Lama Dan Baru Di Database
    public JenisKendaraan(String kodeJk, String namaJk, BigDecimal bobot, byte statusAktif) {
        setKodeJk(kodeJk);
        setNamaJk(namaJk);
        setBobot(bobot);
        setStatusAktif(statusAktif);
    }

    public String getKodeJk() {
        return kodeJk;
    }

    public String getNamaJk() {
        return namaJk;
    }

    public BigDecimal getBobot() {
        return bobot;
    }

    public byte getStatusAktif() {
        return statusAktif;
    }

    public void setKodeJk(String kodeJk) {
        if (kodeJk == null || kodeJk.isBlank()) {
            throw new IllegalArgumentException("Kode Jk Tidak Boleh Kosong!");
        }

        if (!kodeJk.trim().matches("[A-Za-z0-9]{1,15}")) {
            throw new IllegalArgumentException("Kode Jk Hanya Huruf Atau Angka Maksimal 15 Karakter!");
        }

        this.kodeJk = kodeJk.trim().toUpperCase(Locale.ROOT);
    }

    public void setNamaJk(String namaJk) {
        if (namaJk == null || namaJk.isBlank() || namaJk.trim().length() > 60) {
            throw new IllegalArgumentException("Nama Jk Tidak Boleh Kosong, Maksimal 60 Karakter!");
        }

        this.namaJk = namaJk.trim();
    }

    public void setBobot(BigDecimal bobot) {
        if (bobot == null || bobot.compareTo(BigDecimal.ZERO) <= 0 || bobot.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Bobot Tidak Boleh Kosong, Harus Lebih Dari 0 Dan Maksimal 100!");
        }

        if (bobot.stripTrailingZeros().scale() > 3) {
            throw new IllegalArgumentException("Bobot Maksimal 3 Angka Di Belakang Koma!");
        }

        this.bobot = bobot.setScale(3, RoundingMode.UNNECESSARY);

    }

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
    }

    @Override
    public String toString() {
        return kodeJk + " - " + namaJk + " (" + bobot.stripTrailingZeros().toPlainString() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof JenisKendaraan other))
            return false;
        return Objects.equals(kodeJk, other.kodeJk);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kodeJk);
    }
}