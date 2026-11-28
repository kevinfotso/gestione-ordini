import java.math.BigDecimal;

public class RiepilogoOridini {
    private final BigDecimal sommaTotal;
    private final int conteggioPagati;

    public RiepilogoOridini(BigDecimal sommaTotal, int conteggioPagati) {
        this.sommaTotal = sommaTotal;
        this.conteggioPagati = conteggioPagati;
    }

    public BigDecimal getSommaTotal() {return sommaTotal;}
    public int getConteggioPagati() {return conteggioPagati;}

@Override
    public String toString(){
        return "RiepilogoOrdini{sommaTotale=" + sommaTotal + ", conteggioPagati=" + conteggioPagati + "}";
    }
}
