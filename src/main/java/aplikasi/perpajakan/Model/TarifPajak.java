package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;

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

    // Untuk Input Data Baru Di Database (ID AUTO_INCREMENT)
    public TarifPajak(JenisPajak kodeJenis, JenisKendaraan kodeJk, String namaTarif,
            BigDecimal persentasePkb, BigDecimal nominalSwdkllj, BigDecimal biayaAdmin,
            BigDecimal persentaseDendaBulanan, int maksimalBulanDenda, int kepemilikanKe, short tahunBerlaku,
            byte statusAktif) {
        setKodeJenis(kodeJenis);
        setKodeJk(kodeJk);
        setNamaTarif(namaTarif);
        setPersentasePkb(persentasePkb);
        setNominalSwdkllj(nominalSwdkllj);
        setBiayaAdmin(biayaAdmin);
        setPersentaseDendaBulanan(persentaseDendaBulanan);
        setMaksimalBulanDenda(maksimalBulanDenda);
        setKepemilikanKe(kepemilikanKe);
        setTahunBerlaku(tahunBerlaku);
        setStatusAktif(statusAktif);
    }

    // Untuk Membaca Data Dari Database
    public TarifPajak(int idTarif, JenisPajak kodeJenis, JenisKendaraan kodeJk, String namaTarif,
            BigDecimal persentasePkb, BigDecimal nominalSwdkllj, BigDecimal biayaAdmin,
            BigDecimal persentaseDendaBulanan, int maksimalBulanDenda, int kepemilikanKe, short tahunBerlaku,
            byte statusAktif) {
        setIdTarif(idTarif);
        setKodeJenis(kodeJenis);
        setKodeJk(kodeJk);
        setNamaTarif(namaTarif);
        setPersentasePkb(persentasePkb);
        setNominalSwdkllj(nominalSwdkllj);
        setBiayaAdmin(biayaAdmin);
        setPersentaseDendaBulanan(persentaseDendaBulanan);
        setMaksimalBulanDenda(maksimalBulanDenda);
        setKepemilikanKe(kepemilikanKe);
        setTahunBerlaku(tahunBerlaku);
        setStatusAktif(statusAktif);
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

    public String getNamaTarif() {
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
        if (idTarif < 0) {
            throw new IllegalArgumentException("Id Tarif Tidak Boleh Negatif!");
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
        if (nominalSwdkllj == null || nominalSwdkllj.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Nominal Swdkllj Tidak Boleh Kosong Atau Negatif!");
        }

        if (nominalSwdkllj.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Nominal Swdkllj Maksimal 2 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = nominalSwdkllj.setScale(2, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 15) {
            throw new IllegalArgumentException("Nominal Swdkllj Maksimal 13 Angka Di Depan Koma!");
        }

        this.nominalSwdkllj = hasil;
    }

    public void setBiayaAdmin(BigDecimal biayaAdmin) {
        if (biayaAdmin == null || biayaAdmin.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Biaya Admin Tidak Boleh Kosong Atau Negatif!");
        }

        if (biayaAdmin.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Biaya Admin Maksimal 2 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = biayaAdmin.setScale(2, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 15) {
            throw new IllegalArgumentException("Biaya Admin Maksimal 13 Angka Di Depan Koma!");
        }

        this.biayaAdmin = hasil;
    }

    public void setPersentaseDendaBulanan(BigDecimal persentaseDendaBulanan) {
        if (persentaseDendaBulanan == null || persentaseDendaBulanan.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Persentase Denda Bulanan Tidak Boleh Kosong Atau Negatif!");
        }

        if (persentaseDendaBulanan.stripTrailingZeros().scale() > 4) {
            throw new IllegalArgumentException("Persentase Denda Bulanan Maksimal 4 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = persentaseDendaBulanan.setScale(4, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 6) {
            throw new IllegalArgumentException("Persentase Denda Bulanan Maksimal 2 Angka Di Depan Koma!");
        }

        this.persentaseDendaBulanan = hasil;
    }

    public void setMaksimalBulanDenda(int maksimalBulanDenda) {
        if (maksimalBulanDenda <= 0) {
            throw new IllegalArgumentException("Maksimal Bulan Denda Tidak Boleh Negatif/0!");
        }

        this.maksimalBulanDenda = maksimalBulanDenda;
    }

    public void setKepemilikanKe(int kepemilikanKe) {
        if (kepemilikanKe <= 0) {
            throw new IllegalArgumentException("Kepemilikan Ke Tidak Boleh Negatif/0!");
        }

        this.kepemilikanKe = kepemilikanKe;
    }

    public void setTahunBerlaku(short tahunBerlaku) {
        if (tahunBerlaku < 2000 || tahunBerlaku > Year.now().getValue() + 1) {
            throw new IllegalArgumentException("Tahun Berlaku Harus Antara 2000 Dan Tahun Depan!");
        }

        this.tahunBerlaku = tahunBerlaku;
    }

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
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
        if (idTarif == 0 || other.idTarif == 0)
            return false;
        return idTarif == other.idTarif;
    }

    @Override
    public int hashCode() {
        return idTarif == 0 ? System.identityHashCode(this) : Integer.hashCode(idTarif);
    }
}
