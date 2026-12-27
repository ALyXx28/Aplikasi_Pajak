package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Objects;

public class Pembayaran {
    private String kodePembayaran;
    private Tagihan nomorTagihan;
    private Petugas kodeNip;
    private MetodePembayaran kodeMetode;
    private LocalDateTime tanggalBayar;
    private BigDecimal jumlahBayar;
    private String nomorReferensiBank;
    private String statusPembayaran;

    // Untuk Input Data Baru Di Database
    public Pembayaran(String kodePembayaran, Tagihan nomorTagihan, Petugas kodeNip, MetodePembayaran kodeMetode,
            BigDecimal jumlahBayar, String nomorReferensiBank) {
        setKodePembayaran(kodePembayaran);
        setNomorTagihan(nomorTagihan);
        setKodeNip(kodeNip);
        setKodeMetode(kodeMetode);
        setTanggalBayarSekarang();
        setJumlahBayar(jumlahBayar);
        setNomorReferensiBank(nomorReferensiBank);
        setStatusPembayaran("BERHASIL");
    }

    // Untuk Membaca Data Lama Dan Baru Di Database
    public Pembayaran(String kodePembayaran, Tagihan nomorTagihan, Petugas kodeNip, MetodePembayaran kodeMetode,
            LocalDateTime tanggalBayar,
            BigDecimal jumlahBayar, String nomorReferensiBank, String statusPembayaran) {
        setKodePembayaran(kodePembayaran);
        setNomorTagihan(nomorTagihan);
        setKodeNip(kodeNip);
        setKodeMetode(kodeMetode);
        setTanggalBayar(tanggalBayar);
        setJumlahBayar(jumlahBayar);
        setNomorReferensiBank(nomorReferensiBank);
        setStatusPembayaran(statusPembayaran);
    }

    public String getKodePembayaran() {
        return kodePembayaran;
    }

    public Tagihan getNomorTagihan() {
        return nomorTagihan;
    }

    public Petugas getKodeNip() {
        return kodeNip;
    }

    public MetodePembayaran getKodeMetode() {
        return kodeMetode;
    }

    public LocalDateTime getTanggalBayar() {
        return tanggalBayar;
    }

    public BigDecimal getJumlahBayar() {
        return jumlahBayar;
    }

    public String getNomorReferensiBank() {
        return nomorReferensiBank;
    }

    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public void setKodePembayaran(String kodePembayaran) {
        if (kodePembayaran == null || kodePembayaran.isBlank()) {
            throw new IllegalArgumentException("Kode Pembayaran Tidak Boleh Kosong!");
        }

        String nilai = kodePembayaran.trim();

        if (!nilai.matches("[A-Za-z0-9]{1,35}")) {
            throw new IllegalArgumentException(
                    "Kode Pembayaran Hanya Boleh Huruf Atau Angka Maksimal 35 Karakter!");
        }

        this.kodePembayaran = nilai.toUpperCase(Locale.ROOT);
    }

    public void setNomorTagihan(Tagihan nomorTagihan) {
        if (nomorTagihan == null) {
            throw new IllegalArgumentException("Nomor Tagihan Tidak Boleh Kosong!");
        }

        this.nomorTagihan = nomorTagihan;
    }

    public void setKodeNip(Petugas kodeNip) {
        if (kodeNip == null) {
            throw new IllegalArgumentException("Kode Nip Tidak Boleh Kosong!");
        }

        this.kodeNip = kodeNip;
    }

    public void setKodeMetode(MetodePembayaran kodeMetode) {
        if (kodeMetode == null) {
            throw new IllegalArgumentException("Kode Metode Tidak Boleh Kosong!");
        }

        this.kodeMetode = kodeMetode;
    }

    public void setTanggalBayar(LocalDateTime tanggalBayar) {
        if (tanggalBayar == null) {
            throw new IllegalArgumentException("Tanggal Bayar Tidak Boleh Kosong!");
        }

        this.tanggalBayar = tanggalBayar;
    }

    public void setTanggalBayarSekarang() {
        setTanggalBayar(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
    }

    public void setJumlahBayar(BigDecimal jumlahBayar) {
        if (jumlahBayar == null || jumlahBayar.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Jumlah Bayar Tidak Boleh Kosong Dan Harus Lebih Dari 0!");
        }

        if (jumlahBayar.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Jumlah Bayar Maksimal 2 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = jumlahBayar.setScale(2, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 15) {
            throw new IllegalArgumentException("Jumlah Bayar Maksimal 13 Angka Di Depan Koma!");
        }

        this.jumlahBayar = hasil;
    }

    public void setNomorReferensiBank(String nomorReferensiBank) {
        if (nomorReferensiBank == null || nomorReferensiBank.isBlank()) {
            this.nomorReferensiBank = null;
            return;
        }

        String nilai = nomorReferensiBank.trim();

        if (nilai.length() > 60) {
            throw new IllegalArgumentException("Nomor Referensi Bank Maksimal 60 Karakter!");
        }

        this.nomorReferensiBank = nilai;
    }

    public void setStatusPembayaran(String statusPembayaran) {
        if (statusPembayaran == null || statusPembayaran.isBlank()) {
            throw new IllegalArgumentException("Status Pembayaran Tidak Boleh Kosong!");
        }

        String nilai = statusPembayaran.trim().toUpperCase();

        if (!nilai.equals("BERHASIL") && !nilai.equals("PENDING") && !nilai.equals("BATAL")) {
            throw new IllegalArgumentException("Status Pembayaran Hanya Boleh BERHASIL, PENDING, Atau BATAL");
        }

        this.statusPembayaran = nilai;
    }

    @Override
    public String toString() {
        return kodePembayaran + " - " + jumlahBayar + " - " + statusPembayaran;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Pembayaran other))
            return false;
        return Objects.equals(kodePembayaran, other.kodePembayaran);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kodePembayaran);
    }
}
