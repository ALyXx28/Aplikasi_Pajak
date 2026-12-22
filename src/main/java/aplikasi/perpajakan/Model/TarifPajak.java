package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class TarifPajak {
    private int idTarif;
    private JenisPajak kodeJenis;
    private JenisKendaraan kodeJk;
    private String namaTarif;
    private BigDecimal persentasePkb;
    private BigDecimal nominalSwdkllj;
    private BigDecimal biayaAdmin;
    private BigDecimal persentaseDendaBulanan;
    private int maksimalBulanDenda;
    private int kepemilikanKe;
    private short tahunBerlaku;
    private byte statusAktif;

    public TarifPajak(int idTarif, JenisPajak jenisPajak, JenisKendaraan jenisKendaraan, String namaTarif,
            BigDecimal persentasePkb, BigDecimal nominalSwdkllj, BigDecimal biayaAdmin,
            BigDecimal persentaseDendaBulanan, int maksimalBulanDenda, int kepemilikanKe, short tahunBerlaku,
            byte statusAktif) {

    }

    public int getIdTarif() {
        return idTarif;
    }

    public JenisPajak getKodeJenis() {
        return kodeJenis;
    }

    public JenisKendaraan getKodeJk() {
        return kodeJk;
    }

    public String getNamatarif() {
        return namaTarif;
    }

    public BigDecimal getPersentasePkb() {
        return persentasePkb;
    }

    public BigDecimal getNominalSwdkllj() {
        return nominalSwdkllj;
    }

    public BigDecimal getBiayaAdmin() {
        return biayaAdmin;
    }

    public BigDecimal getPersentaseDendaBulanan() {
        return persentaseDendaBulanan;
    }

    public int getMaksimalBulanDenda() {
        return maksimalBulanDenda;
    }

    public int getKepemilikanKe() {
        return kepemilikanKe;
    }

    public short getTahunBerlaku() {
        return tahunBerlaku;
    }

    public byte getStatusAktif() {
        return statusAktif;
    }

    public void setIdTarif(int idTarif) {
        if (idTarif <= 0) {
            throw new IllegalArgumentException("Id Tarif Tidak Boleh 0/Negatif!");
        }

        this.idTarif = idTarif;
    }

    public void setKodeJenis(JenisPajak kodeJenis) {
        if (kodeJenis == null) {
            throw new IllegalArgumentException("Kode Jenis Tidak Boleh Kosong!");
        }

        this.kodeJenis = kodeJenis;
    }

    public void setKodeJk(JenisKendaraan kodeJk) {
        if (kodeJk == null) {
            throw new IllegalArgumentException("Kode Jk Tidak Boleh Kosong!");
        }

        this.kodeJk = kodeJk;
    }

    public void setNamaTarif(String namaTarif) {
        if (namaTarif == null || namaTarif.isBlank()) {
            throw new IllegalArgumentException("Nama Tarif Tidak Boleh Kosong!");
        }

        String nilai = namaTarif.trim();

        if (nilai.length() > 100) {
            throw new IllegalArgumentException("Nama Tarif Hanya Maksimal 100 Karakter!");
        }

        this.namaTarif = nilai;
    }

    public void setPersentasePkb(BigDecimal persentasePkb) {
        if (persentasePkb == null || persentasePkb.compareTo(BigDecimal.ZERO) < 0
                || persentasePkb.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Persentase Pkb Tidak Boleh Kosong, Harus Antara 0 Dan 100!");
        }

        if (persentasePkb.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Persentase Pkb Maksimal 2 Angka Di Belakang Koma!");
        }

        this.persentasePkb = persentasePkb.setScale(2, RoundingMode.UNNECESSARY);
    }

    public void setNominalSwdkllj(BigDecimal nominalSwdkllj) {

    }

    public void setBiayaAdmin(BigDecimal biayaAdmin) {

    }

    public void setPersentaseDendaBulanan(BigDecimal persentaseDendaBulanan) {

    }

    public void setMaksimalBulanDenda(int maksimalBulanDenda) {

    }

    public void setKepemilikanKe(int kepemilikanKe) {

    }

    public void setTahunBerlaku(short tahunBerlaku) {

    }

    public void setStatusAktif(byte statusAktif) {

    }

    @Override
    public String toString() {
        return namaTarif + " -  Kepemilikan Ke " + kepemilikanKe + " - " + tahunBerlaku;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof TarifPajak other))
            return false;
        return Objects.equals(idTarif, other.idTarif);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTarif);
    }
}
