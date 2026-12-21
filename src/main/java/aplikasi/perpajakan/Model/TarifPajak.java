package aplikasi.perpajakan.Model;

import java.math.BigDecimal;

public class TarifPajak {
    private int idTarif;
    private JenisPajak jenisPajak;
    private JenisKendaraan jenisKendaraan;
    private String namaTarif;
    private BigDecimal persentasePkb;
    private BigDecimal nominalSwdkllj;
    private BigDecimal biayaAdmin;
    private BigDecimal persentaseDendaBulanan;
    private int maksimalBulanDenda;
    private int kepemilikanKe;
    private short tahunBerlaku;
    private byte statusAktif;

    public TarifPajak(int idTarif, JenisPajak jenisPajak, JenisKendaraan jenisKendaraan, String namaTarif,
            BigDecimal persentasePkb, BigDecimal nominalSwdkllj, BigDecimal biayaAdmin,
            BigDecimal persentaseDendaBulanan, int maksimalBulanDenda, int kepemilikanKe, short tahunBerlaku,
            byte statusAktif) {

    }
}
