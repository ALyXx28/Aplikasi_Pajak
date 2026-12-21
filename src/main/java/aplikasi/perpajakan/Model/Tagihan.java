package aplikasi.perpajakan.Model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Tagihan {
    private String nomorTagihan;
    private ObjekPajak objekPajak;
    private TarifPajak tarifPajak;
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

    public Tagihan(String nomorTagihan, ObjekPajak objekPajak, TarifPajak tarifPajak, short tahunPajak,
            LocalDate tanggalTerbit, LocalDate tanggalJatuhTempo, BigDecimal nilaiNjkb, BigDecimal bobot,
            BigDecimal pkb, BigDecimal swdkllj, BigDecimal biayaAdmin, BigDecimal totalDenda, BigDecimal totalTagihan,
            String statusTagihan) {

    }
}
