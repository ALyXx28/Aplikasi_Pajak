package aplikasi.perpajakan.Model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Kuitansi {
    private String nomor_kuitansi;
    private LocalDateTime tanggal_cetak;
    // JANGAN LUPA TAMBA MODEL PEMBAYARAN KURANG SATU!!!!!!!
    private String nama_penyetor;
    private int jumlah_cetak;

    // untuk input data baru di database
    public Kuitansi(String nomor_kuitansi,
            String nama_penyetor, int jumlah_cetak) {
        setNomorKuitansi(nomor_kuitansi);
        setTanggalCetakSekarang();
        setNamaPenyetor(nama_penyetor);
        setJumlahCetak(jumlah_cetak);
    }

    // untuk membaca data lama dan baru di database
    public Kuitansi(String nomor_kuitansi, LocalDateTime tanggal_cetak,
            String nama_penyetor, int jumlah_cetak) {
        setNomorKuitansi(nomor_kuitansi);
        setTanggalCetak(tanggal_cetak);
        setNamaPenyetor(nama_penyetor);
        setJumlahCetak(jumlah_cetak);
    }

    public String getNomorKuitansi() {
        return nomor_kuitansi;
    }

    public LocalDateTime getTanggalCetak() {
        return tanggal_cetak;
    }

    public String getNamaPenyetor() {
        return nama_penyetor;
    }

    public int getJumlahCetak() {
        return jumlah_cetak;
    }

    public void setNomorKuitansi(String nomor_kuitansi) {
        if (nomor_kuitansi == null || nomor_kuitansi.isBlank()) {
            throw new IllegalArgumentException("Nomor Kuitansi Tidak Boleh Kosong!");
        }

        String nilai = nomor_kuitansi.trim();

        if (!nilai.matches("[A-Za-z0-9]{1,35}")) {
            throw new IllegalArgumentException("Nomor Kuitansi Hanya Boleh Huruf Atau Angka Maksimal 35 Karakter!");
        }

        this.nomor_kuitansi = nilai;
    }

    public void setTanggalCetak(LocalDateTime tanggal_cetak) {
        if (tanggal_cetak == null) {
            throw new IllegalArgumentException("Tanggal Cetak Tidak Boleh Kosong!");
        }

        this.tanggal_cetak = tanggal_cetak;
    }

    public void setTanggalCetakSekarang() {
        this.tanggal_cetak = LocalDateTime.now();
    }

    public void setNamaPenyetor(String nama_penyetor) {
        if (nama_penyetor == null || nama_penyetor.isBlank()) {
            throw new IllegalArgumentException("Nama Penyetor Tidak Boleh Kosong!");
        }

        String nilai = nama_penyetor.trim();

        if (nilai.length() > 120) {
            throw new IllegalArgumentException("Nama Penyetor Maksimal 120 Karakter!");
        }

        this.nama_penyetor = nilai;
    }

    public void setJumlahCetak(int jumlah_cetak) {
        if (jumlah_cetak <= 0) {
            throw new IllegalArgumentException("Jumlah Cetak Harus Lebih Dari 0!");
        }

        this.jumlah_cetak = jumlah_cetak;
    }

    @Override
    public String toString() {
        return nomor_kuitansi + " - " + nama_penyetor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Kuitansi other))
            return false;
        return Objects.equals(nomor_kuitansi, other.nomor_kuitansi);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nomor_kuitansi);
    }

}
