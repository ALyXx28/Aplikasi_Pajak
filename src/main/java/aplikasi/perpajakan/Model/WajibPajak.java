package aplikasi.perpajakan.Model;

import java.sql.Timestamp;
import java.util.Objects;

public class WajibPajak {
    private String npwpNik;
    private String namaWp;
    private String jenisWp;
    private String namaPenanggungJawab;
    private String alamat;
    private String noTelepon;
    private String email;
    private byte statusAktif;
    private Timestamp tanggalBuat;

    // Buat Input Data Baru Di Database
    public WajibPajak(String npwpNik, String namaWp, String jenisWp, String namaPenanggungJawab, String alamat,
            String noTelepon, String email) {
        setNpwpNik(npwpNik);
        setNamaWp(namaWp);
        setJenisWp(jenisWp);
        setNamaPenanggungJawab(namaPenanggungJawab);
        setAlamat(alamat);
        setNoTelepon(noTelepon);
        setEmail(email);
        setStatusAktif((byte) 1);
    }

    // Buat Membaca Data Lama Dan Baru Di Database
    public WajibPajak(String npwpNik, String namaWp, String jenisWp, String namaPenanggungJawab, String alamat,
            String noTelepon, String email, byte statusAktif, Timestamp tanggalBuat) {
        setNpwpNik(npwpNik);
        setNamaWp(namaWp);
        setJenisWp(jenisWp);
        setNamaPenanggungJawab(namaPenanggungJawab);
        setAlamat(alamat);
        setNoTelepon(noTelepon);
        setEmail(email);
        setStatusAktif(statusAktif);
        setTanggalBuat(tanggalBuat);
    }

    public String getNpwpNik() {
        return npwpNik;
    }

    public String getNamaWp() {
        return namaWp;
    }

    public String getJenisWp() {
        return jenisWp;
    }

    public String getNamaPenanggungJawab() {
        return namaPenanggungJawab;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public String getEmail() {
        return email;
    }

    public byte getStatusAktif() {
        return statusAktif;
    }

    public Timestamp getTanggalBuat() {
        return tanggalBuat;
    }

    public void setNpwpNik(String npwpNik) {
        if (npwpNik == null || !npwpNik.trim().matches("[0-9]{1,25}")) {
            throw new IllegalArgumentException("Npwp Nik Tidak Boleh Kosong, Hanya Angka Maksimal 25 Karakter!");
        }

        this.npwpNik = npwpNik.trim();
    }

    public void setNamaWp(String namaWp) {
        if (namaWp == null || namaWp.isBlank() || namaWp.trim().length() > 150) {
            throw new IllegalArgumentException("Nama Wp Tidak Boleh Kosong, Maksimal 150 Karakter!");
        }

        this.namaWp = namaWp.trim();
    }

    public void setJenisWp(String jenisWp) {
        if (jenisWp == null || jenisWp.isBlank()) {
            throw new IllegalArgumentException("Jenis Wp Tidak Boleh Kosong!");
        }

        String nilai = jenisWp.trim().toUpperCase();

        if (!nilai.equals("PERORANGAN") && !nilai.equals("BADAN")
                && !nilai.equals("INSTANSI_PEMERINTAH")) {
            throw new IllegalArgumentException("Jenis Wp Hanya Boleh PERORANGAN, BADAN Atau INSTANSI PEMERINTAH!");
        }

        this.jenisWp = nilai;
    }

    public void setNamaPenanggungJawab(String namaPenanggungJawab) {
        if (namaPenanggungJawab == null || namaPenanggungJawab.isBlank()) {
            this.namaPenanggungJawab = null;
            return;
        }

        String nilai = namaPenanggungJawab.trim();

        if (nilai.length() > 120) {
            throw new IllegalArgumentException("Nama Penanggung Jawab Maksimal 120 Karakter!");
        }

        this.namaPenanggungJawab = nilai;
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.isBlank()) {
            throw new IllegalArgumentException("Alamat Tidak Boleh Kosong!");
        }

        this.alamat = alamat.trim();
    }

    public void setNoTelepon(String noTelepon) {
        if (noTelepon == null || noTelepon.isBlank()) {
            this.noTelepon = null;
            return;
        }

        String nilai = noTelepon.trim();

        if (nilai.length() > 20 || !nilai.matches("\\+?[0-9]+")) {
            throw new IllegalArgumentException("No Telepon Hanya Angka (Boleh Diawali '+') Maksimal 20 Karakter!");
        }

        this.noTelepon = nilai;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            this.email = null;
            return;
        }

        String nilai = email.trim();

        if (nilai.length() > 100) {
            throw new IllegalArgumentException("Email Maksimal 100 Karakter!");
        }

        if (!nilai.matches(
                "^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9]+(-[A-Za-z0-9]+)*(\\.[A-Za-z0-9]+(-[A-Za-z0-9]+)*)*\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Format Email Tidak Valid!");
        }

        this.email = nilai;
    }

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
    }

    public void setTanggalBuat(Timestamp tanggalBuat) {
        this.tanggalBuat = tanggalBuat;
    }

    @Override
    public String toString() {
        return npwpNik + " - " + namaWp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof WajibPajak other))
            return false;
        return Objects.equals(npwpNik, other.npwpNik);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(npwpNik);
    }
}
