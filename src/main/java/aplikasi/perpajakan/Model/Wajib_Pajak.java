package aplikasi.perpajakan.Model;

import java.sql.Timestamp;

public class Wajib_Pajak {
    private String npwp_nik;
    private String nama_wp;
    private String jenis_wp;
    private String nama_penanggung_jawab;
    private String alamat;
    private String no_telepon;
    private String email;
    private byte status_aktif;
    private Timestamp tanggal_buat;

    public Wajib_Pajak(String npwp_nik, String nama_wp, String jenis_wp, String nama_penanggung_jawab, String alamat,
            String no_telepon, String email, byte status_aktif, Timestamp tanggal_buat) {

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

    public String getNotelepon() {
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
        if (nama_wp == null || nama_wp.isBlank() || nama_wp.trim().length() > 120) {
            throw new IllegalArgumentException("Nama Wp Tidak Boleh Kosong, Maksimal 120 Karakter!");
        }

        this.nama_wp = nama_wp.trim();
    }

    public void setJenisWp(String jenis_wp) {
        if (jenis_wp == null || jenis_wp.isBlank()) {
            throw new IllegalArgumentException("Jenis Wp Tidak Boleh Kosong!");
        }

        String nilai = jenis_wp.trim().toUpperCase();

        if (!nilai.trim().equals("PERORANGAN") && !nilai.equals("BADAN")) {
            throw new IllegalArgumentException("Jenis Wp Hanya Boleh PERORANGAN Atau BADAN");
        }

        this.jenis_wp = nilai;
    }

    public void setNamaPenanggungJawab(String nama_penanggung_jawab) {
        if (nama_penanggung_jawab == null || nama_penanggung_jawab.isBlank()
                || nama_penanggung_jawab.trim().length() > 120) {
            throw new IllegalArgumentException("Nama Penanggung Jawab Tidak Boleh Kosong, Makasimal 120 Karakter!");
        }

        this.nama_penanggung_jawab = nama_penanggung_jawab.trim();
    }

    public void setAlamat(String alamat) {
        if (alamat == null || alamat.isBlank()) {
            throw new  IllegalArgumentException("Alamat Tidak Boleh Kosong!");
        }

        this.alamat = alamat.trim();
    }

    public void setNoTelepon(String no_telepon) {
        
    }

    public void setEmail(String email) {

    }

    public void setStatusAktif(byte status_aktif) {

    }

    public void setTanggalBuat(Timestamp tanggal_buat) {

    }
}
