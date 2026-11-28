    import java.math.BigDecimal;
    import java.util.List;
    import java.math.RoundingMode;



    public class OrdineService {

        public RiepilogoOridini calcolaOrdiniPagatiValidi(List<Ordine> ordini) {

            BigDecimal somma = BigDecimal.ZERO;
            int conteggio = 0;


            //Controllo se la lista in ingresso è nulla o vuota
            if (ordini == null || ordini.isEmpty()) {
                return new RiepilogoOridini(somma.setScale(2, RoundingMode.HALF_UP), 0);

            }


            //Ciclo for-each sugli ordini
            for (Ordine ordine : ordini) {
                if (!isOrdinePagatoValido(ordine)) {
                    continue;
                }
                somma = somma.add(ordine.getImporto());
                conteggio++;
            }

            // Normalizziamo sempre a 2 cifre decimali
            somma = somma.setScale(2, RoundingMode.HALF_UP);
            return new RiepilogoOridini(somma, conteggio);

        }

        private boolean isOrdinePagatoValido(Ordine ordine){

            if (ordine == null) {
                return false;
            }

            // ID obbligatorio e non vuoto
            if (ordine.getId() == null || ordine.getId().isBlank()){
                return false;
            }

            // Stato deve essere esplicitamente "PAGATO" (ignora annullati, in attesa, null, ecc.)
            if (ordine.getStato() == null || !ordine.getStato().trim().equalsIgnoreCase("PAGATO")) {
                return false;
            }

            // Importo obbligatorio e strettamente positivo
            if (ordine.getImporto() == null || ordine.getImporto().compareTo(BigDecimal.ZERO) <= 0) {
                return false;
            }
            return true;
        }

    }






