# Componente: `ControllerAccesso`

## Ruolo architetturale (EDBC)
Controller guardiano delle porte dell'applicazione, dedicato alle operazioni di accesso e di registrazione.

## Responsabilità e collaborazioni
- **Responsabilità principali:** Si occupa dell'avvio dell'applicazione, impostando le singole istanze di `MainFrame`, `SessioneUtente` e `Navigatore`. Effettua il login e la registrazione degli utenti.
- **Classi coinvolte:** Passa il controllo al `ControllerGruppi` dopo un accesso effettuato con successo, ed interagisce con il solo **DAO** di cui necessita, ovvero `ProfiloDAO`.

## Attributi
- `sessioneUtente: SessioneUtente`: Necessario per impostare l'utente loggato dopo avvenuto accesso.
- `profiloDAO: ProfiloDAO`: Il **DAO** incaricato di accedere alle istanze di `Profilo` presenti nel database utilizzato. Il tipo specificato è un'interfaccia e nell'istanziamento dell'elemento relativo a questo riferimento è necessario specificarne l'implementazione.
- `schermataAccesso: SchermataAccesso`: Il `PannelloBase` controllato per eseguire l'accesso.
- `schermataRegistrazione: SchermataRegistrazione`: Il `PannelloBase` controllato per eseguire la registrazione.
- `navigatore: Navigatore`: Controller a cui viene delegato il compito di cambiare il `PannelloBase` sul `MainFrame` e di ricordare le schermate precedenti.

## Metodi rilevanti
- `loginProfilo(String username, char[] password): void`: Prende in input username e password inseriti dall'utente nella schermata d'accesso e tenta di eseguire l'accesso all'applicazione. Valida i campi inseriti, recupera il profilo corrispondente all'username, verifica che la password inserita coincida con quella del profilo estratto dal database e se tutte le precedenti operazioni sono andate a buon fine, imposta l'utente loggato in `sessioneUtente` come l'utente ottenuto e passa il controllo al `ControllerGruppi`. In caso contrario vengono lanciate varie eccezioni legate al business oppure ad errori lato database.
- `validaCredenziali(String username, char[] password): void`: Chiama il metodo validaCampo su tutti i suoi parametri di input. Lancia `CampoNonValidoException`.
- `validaCredenziali(String username, char[] password, char[] passwordRipetuta): void`: Versione di `validaCredenziali` con due password, usata per la registrazione. Lancia `CampoNonValidoException`.
- `validaCampo(String username): void`: Verifica che la stringa `username` rispetti i vincoli di esistenza dell'attributo. Lancia `CampoNonValidoException`.
- `validaCampo(char[] password): void`: Verifica che l'array di char `password` rispetti i vincoli di esistenza dell'attributo. Lancia `CampoNonValidoException`.
- `registraProfilo(String username, char[] password, char[] passwordRipetuta): void`: Dopo aver validato le credenziali con cui si vuole creare un nuovo Profilo, e verificato che l'username non sia già in uso da un altro utente, crea un `nuovoProfilo` e lo salva in `profiloDAO`. Questa operazione riporta alla schermata di accesso. 


## Scelte progettuali
- **Pulizia delle passwords:** Nei metodi `registraProfilo` e `loginProfilo` viene sempre eseguita un'operazione di pulizia delle passwords gestite, per eliminare il prima possibile i reali caratteri delle passwords dalla memoria. Senza questa accortezza, le passwords resterebbero in memoria fino ad attivazione del **garbage collector** della **JVM**. Questo meccanismo è abilitato da una piccola modifica nel costruttore di `Profilo`, che prende una copia della password passata come parametro, piuttosto che il suo reale riferimento. Con un costruttore privo di questa modifica, l'operazione di pulizia password cancellerebbe anche la reale password del profilo selezionato. L'operazione di pulizia è presente in un **finally**, poiché deve essere necessariamente eseguita anche in caso di errore.
- **Utilizzo dei metodi per la navigazione**: Nei metodi di navigazione ad un nuovo pannello deve essere richiamato il metodo apposito di `navigatore`, passando un `Supplier<PannelloBase>` creato al volo all'interno della chiamata al metodo. In questo modo il `navigatore` riceve il riferimento ad un oggetto dotato di un solo metodo (sovrascritto secondo l'interfaccia `Supplier<T>`, il **get()**) che crea quello specifico pannello al quale si desidera navigare, facilitando anche l'operazione per tornare alla schermata precedente (informazioni più dettagliate nella documentazione **'pooNavigatore'**).