package aplikasi.perpajakan.Model;

import java.math.BigDecimal;

public class Njkb {
    private int idNjkb;
    private JenisKendaraan kodeJk;
    private String merek;
    private String tipe;
    private short tahunPembuatan;
    private int kapasitasCc;
    private BigDecimal nilaiNjkb;
    private byte statusAktif;

    public Njkb(int idNkjb, JenisKendaraan kodeJk, String merek, String tipe, Short tahunPembuatan, String kapasitasCc,
            BigDecimal nilaiNjkb, byte statusAktif) {

    }

    public int getIdNjkb() {
        return idNjkb;
    }

    public JenisKendaraan getKodeJk() {
        return kodeJk;
    }

    public String getMerek() {
        return merek;
    }

    public String getTipe() {
        return tipe;
    }

    public short getTahunPembuatan() {
        return tahunPembuatan;
    }

    public int getKapasitasCc() {
        return kapasitasCc;
    }

    public BigDecimal getNilaiNjkb() {
        return nilaiNjkb;
    }

    public byte getStatusAktif() {
        return statusAktif;
    }

    public void setIdNjkb(int idNjkb) {
        if (idNjkb <= 0) {
            throw new IllegalArgumentException("Id Njkb Tidak Boleh Negatif!");
        }

        this.idNjkb = idNjkb;
    }

    public void setKodeJk(JenisKendaraan kodeJk) {
        if (kodeJk == null) {
            throw new IllegalArgumentException("Jenis Kendaraan Tidak Boleh Kosong!");
        }

        this.kodeJk = kodeJk;
    }

    public void setMerek(String merek) {
        if (merek == null || merek.isBlank()) {
            throw new IllegalArgumentException("Merek Tidak Boleh Kosong");
        }

        String nilai = merek.trim();

        if (nilai.length() > 60) {
            throw new IllegalArgumentException("Merek Hanya Boleh Maksimal 60 Karakter");
        }

        this.merek = nilai;
    }
}
