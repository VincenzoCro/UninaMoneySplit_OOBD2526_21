# Componente: `<Profilo>`

## Ruolo architetturale (EDBC)
**Entity** rappresentante dei fruitori dell'applicazione.

## Responsabilità e collaborazioni
- **Responsabilità principali:** Contiene informazioni sugli utenti come `username` e `password`, oltre che metodi per condividere dati pubblici ad ogni **controller di business**.
- **Classi coinvolte:** I **controllers di business** utilizzano questa classe per acquisire i dati di un utente, impostare l'utente loggato in `sessioneUtente` e il solo `ControllerAccesso` ha il permesso di istanziare questa classe.

## Attributi
- `id: Long`: Valore numerico assegnato dal **database**. Alla creazione tramite costruttore è momentaneamente **null**.
- `username: String`: Stringa che rappresenta il nome del `Profilo`. Ha un valore unico: non esistono due utenti con lo stesso `username`. Necessario nel costruttore.
- `password: char[]`: Array di char che assicura l'accesso ai dati di un `Profilo` solamente a chi conosce questo campo. Necessario nel costruttore.
- `dataCreazione: Date`: Data di creazione dell'istanza.
- `percorsoImmagineProfilo: String`: Stringa che contiene il percorso per accedere all'immagine del `Profilo`. E' un campo opzionale, può essere **null**.

## Metodi rilevanti
- `equals(Object obj): boolean`: Verifica l'uguaglianza logica tra due oggetti di questa classe confrontando i campi `username`.
- `hashCode() : int` — Restituisce il codice hash calcolato sullo `username`, garantendo la coerenza con `equals`.

## Scelte progettuali
- **Copia difensiva della password:** Il costruttore inizializza l'attributo `password` eseguendo una copia dell'array ricevuto (`Arrays.copyOf`). Ciò evita problemi di *aliasing*: permette al `ControllerAccesso` di azzerare in sicurezza il proprio array temporaneo tramite `Arrays.fill(password, '\0')` nel blocco `finally` senza cancellare involontariamente la password appena memorizzata nell'oggetto `Profilo`.
- **Uso di `char[]` al posto di `String`:** Essendo `String` immutabile, ogni eventuale manipolazione crea nuove copie che restano in chiaro nella memoria *heap* fino all'intervento non deterministico del Garbage Collector. L'array `char[]` è invece mutabile e consente di sovrascrivere esplicitamente i caratteri in memoria al termine dell'utilizzo.