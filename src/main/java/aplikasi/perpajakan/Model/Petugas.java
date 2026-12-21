package aplikasi.perpajakan.Model;

import java.util.Objects;

public class Petugas {
    private String kodeNip;
    private String namaPetugas;
    private String username;
    private String password;
    private String role;
    private byte statusAktif;

    public Petugas(String kodeNip, String namaPetugas, String username, String password,
            String role, byte statusAktif) {
        setKodeNip(kodeNip);
        setNamaPetugas(namaPetugas);
        setUsername(username);
        setPassword(password);
        setRole(role);
        setStatusAktif(statusAktif);
    }

    public String getKodenip() {
        return kodeNip;
    }

    public String getNamaPetugas() {
        return namaPetugas;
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
        return statusAktif;
    }

    public void setKodeNip(String kodeNip) {
        if (kodeNip == null || !kodeNip.trim().matches("[A-Za-z0-9]{1,25}")) {
            throw new IllegalArgumentException(
                    "Kode Nip Tidak Boleh Kosong, Hanya Boleh Huruf Dan Angka Maksimal 25 Karakter!");
        }

        this.kodeNip = kodeNip.trim();
    }

    public void setNamaPetugas(String namaPetugas) {
        if (namaPetugas == null || namaPetugas.isBlank()) {
            throw new IllegalArgumentException("Nama Petugas Tidak Boleh Kosong!");
        }

        String nilai = namaPetugas.trim();

        if (nilai.length() > 100) {
            throw new IllegalArgumentException("Nama Petugas Makasimal 100 Karakter!");
        }

        this.namaPetugas = nilai;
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

    public void setStatusAktif(byte statusAktif) {
        if (statusAktif != 0 && statusAktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.statusAktif = statusAktif;
    }

    @Override
    public String toString() {
        return kodeNip + " - " + namaPetugas + " (" + role + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Petugas other))
            return false;
        return Objects.equals(kodeNip, other.kodeNip);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(kodeNip);
    }
}
