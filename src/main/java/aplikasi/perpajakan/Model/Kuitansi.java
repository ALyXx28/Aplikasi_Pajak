package aplikasi.perpajakan.Model;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Objects;

public class Kuitansi {
    private String nomorKuitansi;
    private LocalDateTime tanggalCetak;
    private Pembayaran kodePembayaran;
    private String namaPenyetor;
    private int jumlahCetak;

    // untuk input data baru di database
    public Kuitansi(String nomorKuitansi, Pembayaran kodePembayaran,
            String namaPenyetor) {
        setNomorKuitansi(nomorKuitansi);
        setTanggalCetakSekarang();
        setKodePembayaran(kodePembayaran);
        setNamaPenyetor(namaPenyetor);
        setJumlahCetak(1);
    }

    // untuk membaca data lama dan baru di database
    public Kuitansi(String nomorKuitansi, LocalDateTime tanggalCetak,
            Pembayaran kodePembayaran, String namaPenyetor, int jumlahCetak) {
        setNomorKuitansi(nomorKuitansi);
        setTanggalCetak(tanggalCetak);
        setKodePembayaran(kodePembayaran);
        setNamaPenyetor(namaPenyetor);
        setJumlahCetak(jumlahCetak);
    }

    public String getNomorKuitansi() {
        return nomorKuitansi;
    }

    public LocalDateTime getTanggalCetak() {
        return tanggalCetak;
    }

    public Pembayaran getKodePembayaran() {
        return kodePembayaran;
    }

    public String getNamaPenyetor() {
        return namaPenyetor;
    }

    public int getJumlahCetak() {
        return jumlahCetak;
    }

    public void setNomorKuitansi(String nomorKuitansi) {
        if (nomorKuitansi == null || nomorKuitansi.isBlank()) {
            throw new IllegalArgumentException("Nomor Kuitansi Tidak Boleh Kosong!");
        }

        String nilai = nomorKuitansi.trim();

        if (!nilai.matches("[A-Za-z0-9]{1,35}")) {
            throw new IllegalArgumentException("Nomor Kuitansi Hanya Boleh Huruf Atau Angka Maksimal 35 Karakter!");
        }

        this.nomorKuitansi = nilai.toUpperCase(Locale.ROOT);
    }

    public void setTanggalCetak(LocalDateTime tanggalCetak) {
        if (tanggalCetak == null) {
            throw new IllegalArgumentException("Tanggal Cetak Tidak Boleh Kosong!");
        }

        this.tanggalCetak = tanggalCetak;
    }

    public void setTanggalCetakSekarang() {
        setTanggalCetak(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
    }

    public void setKodePembayaran(Pembayaran kodePembayaran) {
        if (kodePembayaran == null) {
            throw new IllegalArgumentException("Kode Pembayaran Tidak Boleh Kosong!");
        }

        this.kodePembayaran = kodePembayaran;
    }

    public void setNamaPenyetor(String namaPenyetor) {
        if (namaPenyetor == null || namaPenyetor.isBlank()) {
            throw new IllegalArgumentException("Nama Penyetor Tidak Boleh Kosong!");
        }

        String nilai = namaPenyetor.trim();

        if (nilai.length() > 120) {
            throw new IllegalArgumentException("Nama Penyetor Maksimal 120 Karakter!");
        }

        this.namaPenyetor = nilai;
    }

    public void setJumlahCetak(int jumlahCetak) {
        if (jumlahCetak <= 0) {
            throw new IllegalArgumentException("Jumlah Cetak Harus Lebih Dari 0!");
        }

        this.jumlahCetak = jumlahCetak;
    }

    @Override
    public String toString() {
        return nomorKuitansi + " - " + namaPenyetor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Kuitansi other))
            return false;
        return Objects.equals(nomorKuitansi, other.nomorKuitansi);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nomorKuitansi);
    }

}
