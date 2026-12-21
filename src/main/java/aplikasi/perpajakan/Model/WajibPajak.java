package aplikasi.perpajakan.Model;

import java.sql.Timestamp;
import java.util.Objects;

public class WajibPajak {
    private String npwp_nik;
    private String nama_wp;
    private String jenis_wp;
    private String nama_penanggung_jawab;
    private String alamat;
    private String no_telepon;
    private String email;
    private byte status_aktif;
    private Timestamp tanggal_buat;

    public WajibPajak(String npwp_nik, String nama_wp, String jenis_wp, String nama_penanggung_jawab, String alamat,
            String no_telepon, String email, byte status_aktif, Timestamp tanggal_buat) {
        setNpwpNik(npwp_nik);
        setNamaWp(nama_wp);
        setJenisWp(jenis_wp);
        setNamaPenanggungJawab(nama_penanggung_jawab);
        setAlamat(alamat);
        setNoTelepon(no_telepon);
        setEmail(email);
        setStatusAktif(status_aktif);
        setTanggalBuat(tanggal_buat);
    }

    public String getNpwpNik() {
        return npwp_nik;
    }

    public String getNamaWp() {
        return nama_wp;
    }

    public String getJenisWp() {
        return jenis_wp;
    }

    public String getNamaPenanggungJawab() {
        return nama_penanggung_jawab;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoTelepon() {
        return no_telepon;
    }

    public String getEmail() {
        return email;
    }

    public byte getStatusAktif() {
        return status_aktif;
    }

    public Timestamp getTanggalBuat() {
        return tanggal_buat;
    }

    public void setNpwpNik(String npwp_nik) {
        if (npwp_nik == null || !npwp_nik.trim().matches("[0-9]{1,25}")) {
            throw new IllegalArgumentException("Npwp Nik Tidak Boleh Kosong, Hanya Angka Maksimal 25 Karakter!");
        }

        this.npwp_nik = npwp_nik.trim();
    }

    public void setNamaWp(String nama_wp) {
        if (nama_wp == null || nama_wp.isBlank() || nama_wp.trim().length() > 150) {
            throw new IllegalArgumentException("Nama Wp Tidak Boleh Kosong, Maksimal 150 Karakter!");
        }

        this.nama_wp = nama_wp.trim();
    }

    public void setJenisWp(String jenis_wp) {
        if (jenis_wp == null || jenis_wp.isBlank()) {
            throw new IllegalArgumentException("Jenis Wp Tidak Boleh Kosong!");
        }

        String nilai = jenis_wp.trim().toUpperCase();

        if (!nilai.trim().equals("PERORANGAN") && !nilai.equals("BADAN")
                && !nilai.trim().equals("INSTANSI_PEMERINTAH")) {
            throw new IllegalArgumentException("Jenis Wp Hanya Boleh PERORANGAN, BADAN Atau INSTANSI PEMERINTAH!");
        }

        this.jenis_wp = nilai;
    }

    public void setNamaPenanggungJawab(String nama_penanggung_jawab) {
        if (nama_penanggung_jawab == null || nama_penanggung_jawab.isBlank()) {
            this.nama_penanggung_jawab = null;
            return;
        }

        String nilai = nama_penanggung_jawab.trim();

        if (nilai.length() > 120) {
            throw new IllegalArgumentException("Nama Penanggung Jawab Maksimal 120 Karakter!");
        }

        this.nama_penanggung_jawab = nilai;
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.isBlank()) {
            throw new IllegalArgumentException("Alamat Tidak Boleh Kosong!");
        }

        this.alamat = alamat.trim();
    }

    public void setNoTelepon(String no_telepon) {
        if (no_telepon == null || no_telepon.isBlank()) {
            this.no_telepon = null;
            return;
        }

        String nilai = no_telepon.trim();

        if (!nilai.matches("[0-9]{1,20}")) {
            throw new IllegalArgumentException("No Telepon Hanya Angka Maksimal 20 Karakter!");
        }

        this.no_telepon = nilai;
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

        if (!nilai.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Format Email Tidak Valid!");
        }

        this.email = nilai;
    }

    public void setStatusAktif(byte status_aktif) {
        if (status_aktif != 0 && status_aktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.status_aktif = status_aktif;
    }

    public void setTanggalBuat(Timestamp tanggal_buat) {
        this.tanggal_buat = tanggal_buat;
    }

    @Override
    public String toString() {
        return npwp_nik + " - " + nama_wp;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof WajibPajak other))
            return false;
        return Objects.equals(npwp_nik, other.npwp_nik);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(npwp_nik);
    }
}
