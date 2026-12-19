package aplikasi.perpajakan.Model;

public class Petugas {
    private String kode_nip;
    private String nama_petugas;
    private String username;
    private String password_hash;
    private String role;
    private byte status_aktif;

    public Petugas(String kode_nip, String nama_petugas, String username, String password_hash,
            String role, byte status_aktif) {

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

    public String getPasswordHash() {
        return password_hash;
    }

    public String getRole() {
        return role;
    }

    public byte getStatusAktif() {
        return status_aktif;
    }

    public void setKodeNip(String kode_nip) {
        if (kode_nip == null || kode_nip.isBlank() || !kode_nip.trim().matches("[A-Za-z0-9]{1,25}")) {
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

    }

    public void setPasswordHash(String password_hash) {

    }

    public void setRole(String role) {

    }

    public void setStatusAktif(byte status_aktif) {

    }
}
