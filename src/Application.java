import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        OrdineService service = new OrdineService();

        // TEST 1 : Ordini misti con decimali, annullati e in attesa
        List<Ordine> test1 = Arrays.asList(
                new Ordine("ORD-001", new BigDecimal("19.99"), "PAGATO"),
                new Ordine("ORD-002", new BigDecimal("10.01"), "pagato"),
                new Ordine("ORD-OO3", new BigDecimal("50.00"), "ANNULLATO"),
                new Ordine("ORD-004", new BigDecimal("25.50"), "IN_ATTESA")
        );
        RiepilogoOridini risultato1 = service.calcolaOrdiniPagatiValidi(test1);
        verificaTest("Test 1 - Ordini validi, decimali e stati da ignorare", new BigDecimal("30.00"), 2, risultato1);


        // TEST 2 : Dati mancanti, importi negativi/zero e oggetti null nella lista
        List<Ordine> test2 = Arrays.asList(
                null,
                new Ordine("", new BigDecimal("15.00"), "PAGATO"),
                new Ordine("ORD-005", null, "PAGATO"),
                new Ordine("ORD-006", new BigDecimal("-10.00"), "PAGATO"),
                new Ordine("ORD-007", new BigDecimal("0.00"), "PAGATO"),
                new Ordine("ORD-008", new BigDecimal("12.35"), null),
                new Ordine("ORD-009", new BigDecimal("42.75"), "PAGATO")

        );
        RiepilogoOridini risultato2 = service.calcolaOrdiniPagatiValidi(test2);
        verificaTest("Test 2 - Dati mancanti e non validi senza errori", new BigDecimal("42.75"), 1, risultato2);

        // TEST 3: Lista null
        RiepilogoOridini risultato3 = service.calcolaOrdiniPagatiValidi(null);
        verificaTest("Test 3 - Lista null", new BigDecimal("0.00"), 0, risultato3);


    }

    private static void verificaTest(String nomeTest, BigDecimal sommaAttesa, int conteggioAtteso, RiepilogoOridini reale){
        boolean superato = sommaAttesa.compareTo(reale.getSommaTotal()) == 0  && conteggioAtteso == reale.getConteggioPagati();

        System.out.println("=== " + nomeTest + " ===");
        System.out.println("Esito ATTESO : somma=" + sommaAttesa + ", conteggio= " + conteggioAtteso);
        System.out.println("Esito REALE : somma=" + reale.getSommaTotal() + ", conteggio= " + reale.getConteggioPagati());
        System.out.println("Stato    : " + (superato ? "PASSATO" : "FALLITO"));
        System.out.println();

    }
}
