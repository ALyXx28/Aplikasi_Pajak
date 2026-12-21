package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class JenisKendaraan {
    private String kode_jk;
    private String nama_jk;
    private BigDecimal bobot;
    private byte status_aktif;

    public JenisKendaraan(String kode_jk, String nama_jk, BigDecimal bobot, byte status) {
        setKodeJk(kode_jk);
        setNamaJk(nama_jk);
        setBobot(bobot);
        setStatusAktif(status);
    }

    public String getKodeJk() {
        return kode_jk;
    }

    public String getNamaJk() {
        return nama_jk;
    }

    public BigDecimal getBobot() {
        return bobot;
    }

    public byte getStatusAktif() {
        return status_aktif;
    }

    public void setKodeJk(String kode_jk) {
        if (kode_jk == null || kode_jk.isBlank()) {
            throw new IllegalArgumentException("Kode Jk Tidak Boleh Kosong!");
        }

        if (!kode_jk.trim().matches("[A-Za-z0-9]{1,15}")) {
            throw new IllegalArgumentException("Kode Jk Hanya Huruf Atau Angka Maksimal 15 Karakter!");
        }

        this.kode_jk = kode_jk.trim();
    }

    public void setNamaJk(String nama_jk) {
        if (nama_jk == null || nama_jk.isBlank() || nama_jk.trim().length() > 60) {
            throw new IllegalArgumentException("Nama Jk Tidak Boleh Kosong, Maksimal 60 Karakter!");
        }

        this.nama_jk = nama_jk.trim();
    }

    public void setBobot(BigDecimal bobot) {
        if (bobot == null || bobot.compareTo(BigDecimal.ZERO) < 0 || bobot.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Bobot Harus Antara 0 Sampai 100!");
        }

        if (bobot.stripTrailingZeros().scale() > 3) {
            throw new IllegalArgumentException("Bobot Maksimal 3 Angka Di Belakang Koma!");
        }

        BigDecimal nilai = bobot.setScale(3, RoundingMode.UNNECESSARY);

        if (nilai.precision() > 6) {
            throw new IllegalArgumentException("Bobot Maksimal 3 Digit Di Depan Koma!");
        }

        this.bobot = nilai;

    }

    public void setStatusAktif(byte status_aktif) {
        if (status_aktif != 0 && status_aktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.status_aktif = status_aktif;
    }

    @Override
    public String toString() {
        return kode_jk + " - " + nama_jk + " (" + bobot.stripTrailingZeros().toPlainString() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof JenisKendaraan other))
            return false;
        return Objects.equals(kode_jk, other.kode_jk);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kode_jk);
    }
}