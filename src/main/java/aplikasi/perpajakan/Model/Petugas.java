package aplikasi.perpajakan.Model;

import java.util.Objects;

public class Petugas {
    private String kode_nip;
    private String nama_petugas;
    private String username;
    private String password;
    private String role;
    private byte status_aktif;

    public Petugas(String kode_nip, String nama_petugas, String username, String password,
            String role, byte status_aktif) {
        setKodeNip(kode_nip);
        setNamaPetugas(nama_petugas);
        setUsername(username);
        setPassword(password);
        setRole(role);
        setStatusAktif(status_aktif);
    }

    public String getKodenip() {
        return kode_nip;
    }

    public String getNamaPetugas() {
        return nama_petugas;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public byte getStatusAktif() {
        return status_aktif;
    }

    public void setKodeNip(String kode_nip) {
        if (kode_nip == null || !kode_nip.trim().matches("[A-Za-z0-9]{1,25}")) {
            throw new IllegalArgumentException(
                    "Kode Nip Tidak Boleh Kosong, Hanya Boleh Huruf Dan Angka Maksimal 25 Karakter!");
        }

        this.kode_nip = kode_nip.trim();
    }

    public void setNamaPetugas(String nama_petugas) {
        if (nama_petugas == null || nama_petugas.isBlank()) {
            throw new IllegalArgumentException("Nama Petugas Tidak Boleh Kosong!");
        }

        String nilai = nama_petugas.trim();

        if (nilai.length() > 100) {
            throw new IllegalArgumentException("Nama Petugas Makasimal 100 Karakter!");
        }

        this.nama_petugas = nilai;
    }

    public void setUsername(String username) {
        if (username == null || !username.trim().matches("[A-Za-z]{1,50}")) {
            throw new IllegalArgumentException(
                    "Username Tidak Boleh Kosong, Username Hanya boleh Huruf Maksimal 50 Karakter!");
        }

        this.username = username.trim();
    }

    public void setPassword(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password Tidak Boleh Kosong!");
        }

        String nilai = password.trim();

        if (nilai.length() > 255) {
            throw new IllegalArgumentException("Password Maksimal 255 karakter!");
        }

        this.password = nilai;

    }

    public void setRole(String role) {
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("Role Tidak Boleh Kosong!");
        }

        String nilai = role.trim().toUpperCase();

        if (!nilai.equals("ADMIN") && !nilai.equals("OPERATOR") && !nilai.equals("KASIR")) {
            throw new IllegalArgumentException("Role Hanya Boleh ADMIN, OPERATOR Atau KASIR!");
        }

        this.role = nilai;
    }

    public void setStatusAktif(byte status_aktif) {
        if (status_aktif != 0 && status_aktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.status_aktif = status_aktif;
    }

    @Override
    public String toString() {
        return kode_nip + " - " + nama_petugas + " (" + role + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Petugas other))
            return false;
        return Objects.equals(kode_nip, other.kode_nip);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kode_nip);
    }
}
