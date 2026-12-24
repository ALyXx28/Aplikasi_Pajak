package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

public class Denda {
    private int idDenda;
    private Tagihan nomorTagihan;
    private BigDecimal persentaseDenda;
    private BigDecimal nominalDenda;
    private LocalDate tanggalJatuhTempo;
    private String statusDenda;

    // Untuk Input Data Baru Di Database (ID AUTO_INCREMENT, tanggal jatuh tempo hari ini)
    public Denda(Tagihan nomorTagihan, BigDecimal persentaseDenda,
            BigDecimal nominalDenda, String statusDenda) {
        setNomorTagihan(nomorTagihan);
        setPersentaseDenda(persentaseDenda);
        setNominalDenda(nominalDenda);
        setTanggalJatuhTempoSekarang();
        setStatusDenda(statusDenda);
    }

    // Untuk Input Data Baru Di Database (ID AUTO_INCREMENT, tanggal jatuh tempo ditentukan)
    public Denda(Tagihan nomorTagihan, BigDecimal persentaseDenda,
            BigDecimal nominalDenda, LocalDate tanggalJatuhTempo, String statusDenda) {
        setNomorTagihan(nomorTagihan);
        setPersentaseDenda(persentaseDenda);
        setNominalDenda(nominalDenda);
        setTanggalJatuhTempo(tanggalJatuhTempo);
        setStatusDenda(statusDenda);
    }

    // Untuk Membaca Data Lama Dan Baru Di Database
    public Denda(int idDenda, Tagihan nomorTagihan, BigDecimal persentaseDenda,
            BigDecimal nominalDenda, LocalDate tanggalJatuhTempo, String statusDenda) {
        setIdDenda(idDenda);
        setNomorTagihan(nomorTagihan);
        setPersentaseDenda(persentaseDenda);
        setNominalDenda(nominalDenda);
        setTanggalJatuhTempo(tanggalJatuhTempo);
        setStatusDenda(statusDenda);
    }

    public int getIdDenda() {
        return idDenda;
    }

    public Tagihan getNomorTagihan() {
        return nomorTagihan;
    }

    public BigDecimal getPersentaseDenda() {
        return persentaseDenda;
    }

    public BigDecimal getNominalDenda() {
        return nominalDenda;
    }

    public LocalDate getTanggalJatuhTempo() {
        return tanggalJatuhTempo;
    }

    public String getStatusDenda() {
        return statusDenda;
    }

    public void setIdDenda(int idDenda) {
        if (idDenda < 0) {
            throw new IllegalArgumentException("Id Denda Tidak Boleh Negatif!");
        }

        this.idDenda = idDenda;
    }

    public void setNomorTagihan(Tagihan nomorTagihan) {
        if (nomorTagihan == null) {
            throw new IllegalArgumentException("Nomor Tagihan Tidak Boleh Kosong!");
        }

        this.nomorTagihan = nomorTagihan;
    }

    public void setPersentaseDenda(BigDecimal persentaseDenda) {
        if (persentaseDenda == null || persentaseDenda.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Persentase Denda Tidak Boleh Kosong Atau Negatif!");
        }

        if (persentaseDenda.stripTrailingZeros().scale() > 4) {
            throw new IllegalArgumentException("Persentase Denda Maksimal 4 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = persentaseDenda.setScale(4, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 6) {
            throw new IllegalArgumentException("Persentase Denda Maksimal 2 Angka Di Depan Koma!");
        }

        this.persentaseDenda = hasil;
    }

    public void setNominalDenda(BigDecimal nominalDenda) {
        if (nominalDenda == null || nominalDenda.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Nominal Denda Tidak Boleh Kosong Atau Negatif!");
        }

        if (nominalDenda.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Nominal Denda Maksimal 2 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = nominalDenda.setScale(2, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 15) {
            throw new IllegalArgumentException("Nominal Denda Maksimal 13 Angka Di Depan Koma!");
        }

        this.nominalDenda = hasil;
    }

    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) {
        if (tanggalJatuhTempo == null) {
            throw new IllegalArgumentException("Tanggal Jatuh Tempo Tidak Boleh Kosong!");
        }

        this.tanggalJatuhTempo = tanggalJatuhTempo;
    }

    public void setTanggalJatuhTempoSekarang() {
        this.tanggalJatuhTempo = LocalDate.now();
    }

    public void setStatusDenda(String statusDenda) {
        if (statusDenda == null || statusDenda.isBlank()) {
            throw new IllegalArgumentException("Status Denda Tidak Boleh Kosong!");
        }

        String nilai = statusDenda.trim().toUpperCase();

        if (!nilai.equals("AKTIF") && !nilai.equals("DIBAYAR") && !nilai.equals("DIHAPUS")) {
            throw new IllegalArgumentException("Status Denda Hanya Boleh AKTIF, DIBAYAR, Atau DIHAPUS!");
        }

        this.statusDenda = nilai;
    }

    @Override
    public String toString() {
        return idDenda + " - " + nominalDenda + " - " + tanggalJatuhTempo + " - " + statusDenda;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Denda other))
            return false;
        if (idDenda == 0 || other.idDenda == 0)
            return false;
        return idDenda == other.idDenda;
    }

    @Override
    public int hashCode() {
        return idDenda == 0 ? System.identityHashCode(this) : Integer.hashCode(idDenda);
    }
}
