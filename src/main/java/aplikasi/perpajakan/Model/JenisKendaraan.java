package aplikasi.perpajakan.Model;

import java.math.BigDecimal;

public class JenisKendaraan {

    private int id_jk;
    private String kode_jk;
    private String nama_jk;
    private BigDecimal bobot;
    private byte status_aktif;

    public JenisKendaraan(int id_jk, String kode_jk, String nama_jk, BigDecimal bobot, byte status) {
        setIdJk(id_jk);
        setKodeJk(kode_jk);
        setNamaJk(nama_jk);
        setBobot(bobot);
        setStatusAktif(status);
    }

    public int getIdJk() {
        return id_jk;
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

    public void setIdJk(int id_jk) {
        if (id_jk < 0) {
            throw new IllegalArgumentException("Id Jk Tidak Boleh Negatif!");
        }

        this.id_jk = id_jk;
    }

    public void setKodeJk(String kode_jk) {
        if (kode_jk == null || kode_jk.isBlank()) {
            throw new IllegalArgumentException("Kode Jk Tidak Boleh Kosong!");
        }

        if (!kode_jk.trim().matches("[A-Za-z0-9_-]{1,15}")) {
            throw new IllegalArgumentException("Kode Jk Hanya Huruf, Angka, _ Atau -, Maksimal 15 Karakter!");
        }

        this.kode_jk = kode_jk.trim();
    }

    public void setNamaJk(String nama_jk) {
        if (nama_jk == null || nama_jk.isBlank()) {
            throw new IllegalArgumentException("Nama Jk Tidak Boleh Kosong!");
        }

        if (nama_jk.trim().length() > 60) {
            throw new IllegalArgumentException("Nama Jk Maksimal 60 Karakter!");
        }

        this.nama_jk = nama_jk.trim();
    }

    public void setBobot(BigDecimal bobot) {
        if (bobot == null || bobot.compareTo(BigDecimal.ZERO) < 0 || bobot.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Bobot Harus Antara 0 Sampai 100!");
        }

        this.bobot = bobot;
    }

    public void setStatusAktif(byte status_aktif) {
        if (status_aktif != 0 && status_aktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.status_aktif = status_aktif;
    }

    @Override
    public String toString() {
        return nama_jk;
    }
}