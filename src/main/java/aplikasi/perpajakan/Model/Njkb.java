package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;
import java.util.Locale;
import java.util.Objects;

public class Njkb {
    private int idNjkb;
    private JenisKendaraan kodeJk;
    private String merek;
    private String tipe;
    private short tahunPembuatan;
    private int kapasitasCc;
    private BigDecimal nilaiNjkb;
    private byte statusAktif;

    // Untuk Input Data Baru Di Database (ID AUTO_INCREMENT)
    public Njkb(JenisKendaraan kodeJk, String merek, String tipe, short tahunPembuatan, int kapasitasCc,
            BigDecimal nilaiNjkb) {
        setKodeJk(kodeJk);
        setMerek(merek);
        setTipe(tipe);
        setTahunPembuatan(tahunPembuatan);
        setKapasitasCc(kapasitasCc);
        setNilaiNjkb(nilaiNjkb);
        setStatusAktif((byte) 1);
    }

    // Untuk Membaca Data Dari Database
    public Njkb(int idNjkb, JenisKendaraan kodeJk, String merek, String tipe, short tahunPembuatan, int kapasitasCc,
            BigDecimal nilaiNjkb, byte statusAktif) {
        setIdNjkb(idNjkb);
        setKodeJk(kodeJk);
        setMerek(merek);
        setTipe(tipe);
        setTahunPembuatan(tahunPembuatan);
        setKapasitasCc(kapasitasCc);
        setNilaiNjkb(nilaiNjkb);
        setStatusAktif(statusAktif);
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
        if (idNjkb < 0) {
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

    public void setTipe(String tipe) {
        if (tipe == null || tipe.isBlank()) {
            throw new IllegalArgumentException("Tipe Tidak Boleh Kosong");
        }

        String nilai = tipe.trim();

        if (nilai.length() > 120) {
            throw new IllegalArgumentException("Tipe Maksimal 120 Karakter!");
        }

        this.tipe = nilai;
    }

    public void setTahunPembuatan(short tahunPembuatan) {
        if (tahunPembuatan < 1900 || tahunPembuatan > Year.now().getValue()) {
            throw new IllegalArgumentException(
                    "Tahun Pembuatan Tidak Boleh Di Bawah 1900 Atau Dari Masa Depan!");
        }
        this.tahunPembuatan = tahunPembuatan;
    }

    public void setKapasitasCc(int kapasitasCc) {
        if (kapasitasCc <= 0) {
            throw new IllegalArgumentException("Kapasitas Cc Harus Lebih Dari 0!");
        }
        this.kapasitasCc = kapasitasCc;
    }

    public void setNilaiNjkb(BigDecimal nilaiNjkb) {
        if (nilaiNjkb == null || nilaiNjkb.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Nilai Njkb Tidak Boleh Kosong, Harus Lebih Dari 0!");
        }

        if (nilaiNjkb.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Nilai Njkb Maksimal 2 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = nilaiNjkb.setScale(2, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 15) {
            throw new IllegalArgumentException("Nilai Njkb Maksimal 13 Digit Di Depan Koma!");
        }

        this.nilaiNjkb = hasil;
    }

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
    }

    @Override
    public String toString() {
        return idNjkb + " - " + kodeJk + " - " + merek + " - " + tipe + " - " + tahunPembuatan + " - " + kapasitasCc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Njkb other))
            return false;
        return tahunPembuatan == other.tahunPembuatan
                && Objects.equals(merek.toLowerCase(Locale.ROOT), other.merek.toLowerCase(Locale.ROOT))
                && Objects.equals(tipe.toLowerCase(Locale.ROOT), other.tipe.toLowerCase(Locale.ROOT));
    }

    @Override
    public int hashCode() {
        return Objects.hash(merek.toLowerCase(Locale.ROOT), tipe.toLowerCase(Locale.ROOT), tahunPembuatan);
    }
}
