import java.math.BigDecimal;

public class Ordini {
    private final String id;
    private final BigDecimal importo;
    private final String stato;


    public Ordini(String id, BigDecimal importo, String stato) {
        this.id = id;
        this.importo = importo;
        this.stato = stato;
    }

    public String getId() {return id;}
    public BigDecimal getImporto() {return importo;}
    public String getStato() {return stato;}
}
