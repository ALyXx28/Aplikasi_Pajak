package aplikasi.perpajakan.Model;

public class JenisPajak {
    private String kode_jenis;
    private String nama_jp;
    private String deskripsi;
    private byte status_aktif;

    public JenisPajak(String kode_jenis, String nama_jp, String deskripsi, byte status_aktif) {
        setKodeJenis(kode_jenis);
        setNamaJp(nama_jp);
        setDeskripsi(deskripsi);
        setStatusAktif(status_aktif);
    }

    public String getKodeJenis() {
        return kode_jenis;
    }

    public String getNamaJp() {
        return nama_jp;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public byte getStatusAktif() {
        return status_aktif;
    }

    public void setKodeJenis(String kode_jenis) {
        if (kode_jenis == null || kode_jenis.isBlank()) {
            throw new IllegalArgumentException("Kode Jenis Tidak Boleh Kosong!");
        }

        if (!kode_jenis.trim().matches("[A-Za-z0-9]{1,15}")) {
            throw new IllegalArgumentException("Kode Jenis Hanya Huruf Atau Angka Maksimal 15 Karakter!");
        }

        this.kode_jenis = kode_jenis.trim();
    }

    public void setNamaJp(String nama_jp) {
        if (nama_jp == null || nama_jp.isBlank() || nama_jp.trim().length() > 100) {
            throw new IllegalArgumentException("Nama Jp Tidak Boleh Kosong, Maksimal 100 Karakter!");
        }

        this.nama_jp = nama_jp.trim();
    }

    public void setDeskripsi(String deskripsi) {
        if (deskripsi == null || deskripsi.isBlank()) {
            this.deskripsi = null;
        } else {
            this.deskripsi = deskripsi.trim();
        }

    }

    public void setStatusAktif(byte status_aktif) {
        if (status_aktif != 0 && status_aktif != 1) {
            throw new IllegalArgumentException("Status Aktif Hanya Boleh 0 Atau 1!");
        }

        this.status_aktif = status_aktif;
    }

    @Override
    public String toString() {
        return nama_jp;
    }
}
