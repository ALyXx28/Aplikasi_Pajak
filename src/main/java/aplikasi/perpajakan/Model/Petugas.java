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
        return  id_petugas;
    }

    public String getNipKode() {
        return nip_kode;
    }

    public String getNamaPetugas() {
        return nama_petugas;
    }

    public String getUsername() {
        return  username;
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
}
