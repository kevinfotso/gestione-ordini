# Gestione Ordini — Prova Tecnica Java

Applicazione Java che calcola la **somma totale** e il **conteggio** dei soli ordini **pagati e validi** a partire da una lista di ordini (ID, importo, stato).

## Scelte tecniche
- **Precisione sui decimali:** utilizzo di `BigDecimal` (con arrotondamento `RoundingMode.HALF_UP` a 2 decimali) invece di `double` per evitare errori di approssimazione nei calcoli monetari.
- **Gestione difensiva dei dati:** la funzione verifica che la lista non sia `null` o vuota e ignora senza generare eccezioni gli ordini `null`, con ID mancante/vuoto, con importo `null` o `<= 0` e con stato diverso da `"PAGATO"` (ignorando quindi `"ANNULLATO"`, `"IN_ATTESA"`, valori `null`, ecc.).
- **Separazione delle responsabilità:** modello dati (`Ordine`, `RiepilogoOrdini`), logica di business (`OrdineService`) e classe di avvio/test (`Application`).

## Come eseguire
1. Aprire il progetto in IntelliJ IDEA (o qualsiasi IDE Java).
2. Eseguire il metodo `main` della classe `Application.java`.

## Test eseguiti
- **Test 1 (Ordini misti con decimali e stati da ignorare):** somma attesa `30.00`, conteggio atteso `2` -> **PASSATO**
- **Test 2 (Dati mancanti, `null` e importi non validi):** somma attesa `42.75`, conteggio atteso `1` -> **PASSATO**
- **Test 3 (Lista `null`):** somma attesa `0.00`, conteggio atteso `0` -> **PASSATO**
