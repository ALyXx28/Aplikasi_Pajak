package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Year;
import java.util.Locale;
import java.util.Objects;

public class Tagihan {
    private String nomorTagihan;
    private ObjekPajak noPolisi;
    private TarifPajak idTarif;
    private short tahunPajak;
    private LocalDate tanggalTerbit;
    private LocalDate tanggalJatuhTempo;
    private BigDecimal nilaiNjkb;
    private BigDecimal bobot;
    private BigDecimal pkb;
    private BigDecimal swdkllj;
    private BigDecimal biayaAdmin;
    private BigDecimal totalDenda;
    private BigDecimal totalTagihan;
    private String statusTagihan;

    // Untuk Input Data Baru Di Database (tanggal terbit otomatis hari ini)
    public Tagihan(String nomorTagihan, ObjekPajak noPolisi, TarifPajak idTarif,
            LocalDate tanggalJatuhTempo, BigDecimal nilaiNjkb, BigDecimal pkb,
            BigDecimal totalTagihan) {
        this(nomorTagihan, noPolisi, idTarif, LocalDate.now(), tanggalJatuhTempo, nilaiNjkb, pkb, totalTagihan);
    }

    // Untuk Input Data Baru Di Database (termasuk tagihan dengan jatuh tempo lampau)
    public Tagihan(String nomorTagihan, ObjekPajak noPolisi, TarifPajak idTarif,
            LocalDate tanggalTerbit, LocalDate tanggalJatuhTempo, BigDecimal nilaiNjkb, BigDecimal pkb,
            BigDecimal totalTagihan) {
        setNomorTagihan(nomorTagihan);
        setNoPolisi(noPolisi);
        setIdTarif(idTarif);
        setPeriode(tanggalTerbit, tanggalJatuhTempo);
        setTahunPajakSekarang(tanggalJatuhTempo);
        setNilaiNjkb(nilaiNjkb);
        setBobot(idTarif.getKodeJk().getBobot());
        setPkb(pkb);
        setSwdkllj(idTarif.getNominalSwdkllj());
        setBiayaAdmin(idTarif.getBiayaAdmin());
        setTotalDenda(BigDecimal.ZERO);
        setTotalTagihan(totalTagihan);
        setStatusTagihan("BELUM_BAYAR");
    }

    // Untuk Membaca Data Lama Dan Baru Di Database
    public Tagihan(String nomorTagihan, ObjekPajak noPolisi, TarifPajak idTarif, short tahunPajak,
            LocalDate tanggalTerbit, LocalDate tanggalJatuhTempo, BigDecimal nilaiNjkb, BigDecimal bobot,
            BigDecimal pkb, BigDecimal swdkllj, BigDecimal biayaAdmin, BigDecimal totalDenda, BigDecimal totalTagihan,
            String statusTagihan) {
        setNomorTagihan(nomorTagihan);
        setNoPolisi(noPolisi);
        setIdTarif(idTarif);
        setTahunPajak(tahunPajak);
        setTanggalTerbit(tanggalTerbit);
        setTanggalJatuhTempo(tanggalJatuhTempo);
        setNilaiNjkb(nilaiNjkb);
        setBobot(bobot);
        setPkb(pkb);
        setSwdkllj(swdkllj);
        setBiayaAdmin(biayaAdmin);
        setTotalDenda(totalDenda);
        setTotalTagihan(totalTagihan);
        setStatusTagihan(statusTagihan);
    }

    public String getNomorTagihan() {
        return nomorTagihan;
    }

    public ObjekPajak getNoPolisi() {
        return noPolisi;
    }

    public TarifPajak getIdTarif() {
        return idTarif;
    }

    public short getTahunPajak() {
        return tahunPajak;
    }

    public LocalDate getTanggalTerbit() {
        return tanggalTerbit;
    }

    public LocalDate getTanggalJatuhTempo() {
        return tanggalJatuhTempo;
    }

    public BigDecimal getNilaiNjkb() {
        return nilaiNjkb;
    }

    public BigDecimal getBobot() {
        return bobot;
    }

    public BigDecimal getPkb() {
        return pkb;
    }

    public BigDecimal getSwdkllj() {
        return swdkllj;
    }

    public BigDecimal getBiayaAdmin() {
        return biayaAdmin;
    }

    public BigDecimal getTotalDenda() {
        return totalDenda;
    }

    public BigDecimal getTotalTagihan() {
        return totalTagihan;
    }

    public String getStatusTagihan() {
        return statusTagihan;
    }

    public void setNomorTagihan(String nomorTagihan) {
        if (nomorTagihan == null || nomorTagihan.isBlank()) {
            throw new IllegalArgumentException("Nomor Tagihan Tidak Boleh Kosong!");
        }

        String nilai = nomorTagihan.trim();

        if (!nilai.matches("[A-Za-z0-9]{1,35}")) {
            throw new IllegalArgumentException(
                    "Nomor Tagihan Hanya Boleh Huruf Atau Angka Maksimal 35 Karakter!");
        }

        this.nomorTagihan = nilai.toUpperCase(Locale.ROOT);
    }

    public void setNoPolisi(ObjekPajak noPolisi) {
        if (noPolisi == null) {
            throw new IllegalArgumentException("Objek Pajak Tidak Boleh Kosong!");
        }

        this.noPolisi = noPolisi;
    }

    public void setIdTarif(TarifPajak idTarif) {
        if (idTarif == null) {
            throw new IllegalArgumentException("Tarif Pajak Tidak Boleh Kosong!");
        }

        this.idTarif = idTarif;
    }

    public void setTahunPajak(short tahunPajak) {
        if (tahunPajak < 2000 || tahunPajak > Year.now().getValue() + 1) {
            throw new IllegalArgumentException("Tahun Pajak Harus Antara 2000 Dan Tahun Depan!");
        }

        this.tahunPajak = tahunPajak;
    }

    public void setTahunPajakSekarang(LocalDate tanggalJatuhTempo) {
        if (tanggalJatuhTempo == null) {
            throw new IllegalArgumentException("Tanggal Jatuh Tempo Tidak Boleh Kosong!");
        }

        setTahunPajak((short) tanggalJatuhTempo.getYear());
    }

    public void setPeriode(LocalDate tanggalTerbit, LocalDate tanggalJatuhTempo) {
        if (tanggalTerbit == null) {
            throw new IllegalArgumentException("Tanggal Terbit Tidak Boleh Kosong!");
        }
        if (tanggalJatuhTempo == null) {
            throw new IllegalArgumentException("Tanggal Jatuh Tempo Tidak Boleh Kosong!");
        }
        if (tanggalJatuhTempo.isBefore(tanggalTerbit)) {
            throw new IllegalArgumentException("Tanggal Jatuh Tempo Tidak Boleh Sebelum Tanggal Terbit!");
        }

        this.tanggalTerbit = tanggalTerbit;
        this.tanggalJatuhTempo = tanggalJatuhTempo;
    }

    public BigDecimal hitungTotalTagihan() {
        return pkb.add(swdkllj).add(biayaAdmin).add(totalDenda).setScale(2, RoundingMode.UNNECESSARY);
    }

    public boolean isTotalTagihanSesuai() {
        return totalTagihan.compareTo(hitungTotalTagihan()) == 0;
    }

    public void setTanggalTerbit(LocalDate tanggalTerbit) {
        if (tanggalTerbit == null) {
            throw new IllegalArgumentException("Tanggal Terbit Tidak Boleh Kosong!");
        }

        if (this.tanggalJatuhTempo != null && this.tanggalJatuhTempo.isBefore(tanggalTerbit)) {
            throw new IllegalArgumentException("Tanggal Terbit Tidak Boleh Setelah Tanggal Jatuh Tempo!");
        }

        this.tanggalTerbit = tanggalTerbit;
    }

    public void setTanggalTerbitSekarang() {
        setTanggalTerbit(LocalDate.now());
    }

    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) {
        if (tanggalJatuhTempo == null) {
            throw new IllegalArgumentException("Tanggal Jatuh Tempo Tidak Boleh Kosong!");
        }

        if (this.tanggalTerbit != null && tanggalJatuhTempo.isBefore(this.tanggalTerbit)) {
            throw new IllegalArgumentException("Tanggal Jatuh Tempo Tidak Boleh Sebelum Tanggal Terbit!");
        }

        this.tanggalJatuhTempo = tanggalJatuhTempo;
    }

    public void setNilaiNjkb(BigDecimal nilaiNjkb) {
        this.nilaiNjkb = validasiNominal(nilaiNjkb, "Nilai Njkb", false);
    }

    public void setBobot(BigDecimal bobot) {
        if (bobot == null || bobot.compareTo(BigDecimal.ZERO) <= 0 || bobot.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Bobot Tidak Boleh Kosong, Harus Lebih Dari 0 Dan Maksimal 100!");
        }

        if (bobot.stripTrailingZeros().scale() > 3) {
            throw new IllegalArgumentException("Bobot Maksimal 3 Angka Di Belakang Koma!");
        }

        this.bobot = bobot.setScale(3, RoundingMode.UNNECESSARY);
    }

    public void setPkb(BigDecimal pkb) {
        this.pkb = validasiNominal(pkb, "PKB", false);
    }

    public void setSwdkllj(BigDecimal swdkllj) {
        this.swdkllj = validasiNominal(swdkllj, "SWDKLLJ", true);
    }

    public void setBiayaAdmin(BigDecimal biayaAdmin) {
        this.biayaAdmin = validasiNominal(biayaAdmin, "Biaya Admin", true);
    }

    public void setTotalDenda(BigDecimal totalDenda) {
        this.totalDenda = validasiNominal(totalDenda, "Total Denda", true);
    }

    public void setTotalTagihan(BigDecimal totalTagihan) {
        this.totalTagihan = validasiNominal(totalTagihan, "Total Tagihan", false);
    }

    private BigDecimal validasiNominal(BigDecimal nilai, String namaField, boolean bolehNol) {
        if (nilai == null) {
            throw new IllegalArgumentException(namaField + " Tidak Boleh Kosong!");
        }

        if (bolehNol ? nilai.compareTo(BigDecimal.ZERO) < 0 : nilai.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    namaField + (bolehNol ? " Tidak Boleh Negatif!" : " Harus Lebih Dari 0!"));
        }

        if (nilai.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException(namaField + " Maksimal 2 Angka Di Belakang Koma!");
        }

        BigDecimal hasil = nilai.setScale(2, RoundingMode.UNNECESSARY);

        if (hasil.precision() > 15) {
            throw new IllegalArgumentException(namaField + " Maksimal 13 Angka Di Depan Koma!");
        }

        return hasil;
    }

    public void setStatusTagihan(String statusTagihan) {
        if (statusTagihan == null || statusTagihan.isBlank()) {
            throw new IllegalArgumentException("Status Tagihan Tidak Boleh Kosong!");
        }

        String nilai = statusTagihan.trim().toUpperCase();

        if (!nilai.equals("BELUM_BAYAR") && !nilai.equals("LUNAS") && !nilai.equals("BATAL")) {
            throw new IllegalArgumentException("Status Tagihan Hanya Boleh BELUM_BAYAR, LUNAS, Atau BATAL!");
        }

        this.statusTagihan = nilai;
    }

    @Override
    public String toString() {
        return nomorTagihan + " - " + noPolisi.getNoPolisi() + " (" + tahunPajak + ") - " + statusTagihan;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Tagihan other))
            return false;
        return Objects.equals(nomorTagihan, other.nomorTagihan);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nomorTagihan);
    }
}
