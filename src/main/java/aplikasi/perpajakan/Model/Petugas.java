package aplikasi.perpajakan.Model;

public class Petugas {
    private int id_petugas;
    private String nip_kode;
    private String nama_petugas;
    private String username;
    private String password_hash;
    private String role;
    private byte status_aktif;

    public Petugas(int id_petugas, String nip_kode, String nama_petugas, String username, String password_hash,
            String role, byte status_aktif) {

    }

    public int getIdPetugas() {
        return id_petugas;
    }

    public String getNipKode() {
        return nip_kode;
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

    public void setIdPetugas(int id_petugas) {
        if (id_petugas <= 0) {
            throw new IllegalArgumentException("Id Petugas Tidak Boleh Negatif!");
        }

        this.id_petugas = id_petugas;
    }

    public void setNipKode(String nip_kode) {
        // if (nip_kode == null || nip_kode.isBlank() || ) {
            
        // }
    }

    public void setNamaPetugas(String nama_petugas) {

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
