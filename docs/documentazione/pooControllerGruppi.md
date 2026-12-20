# Componente: `ControllerGruppi`

## Ruolo architetturale (EDBC)
Controller incaricato di gestire le operazioni che coinvolgono maggiormente la classe `Gruppo`.

## Responsabilità e collaborazioni
- **Responsabilità principali:** Una volta creato, imbandisce la `SchermataHome` popolandola dei gruppi a cui appartiene l'utente loggato in `SessioneUtente`.
- **Classi coinvolte:** Raccoglie, crea e gestisce i dati relativi alle classi `Gruppo`, `Invito` e `Partecipazione` tramite le interfacce `GruppoDAO`, `InvitoDAO` e `PartecipazioneDAO`. Inoltre, necessita di accedere alle informazioni dell'unica istanza di `SessioneUtente` e di `Navigatore`.

## Attributi
- `sessioneUtente: SessioneUtente`: Utilizzato per conservare e recuperare le informazioni sulla sessione dell'utente, come il riferimento al `Profilo` in uso e al `Gruppo` selezionato. E' **final**.
- `navigatore: Navigatore`: Controller a cui viene delegato il compito di cambiare il `PannelloBase` sul `MainFrame` e di ricordare le schermate precedenti. E' **final**.
- `gruppoDAO: GruppoDAO`: Il **DAO** incaricato di accedere alle istanze di `Gruppo` presenti nel database utilizzato. Il tipo specificato è un'interfaccia e nell'istanziamento dell'elemento relativo a questo riferimento è necessario specificarne l'implementazione.
- `schermataHome: SchermataHome`: Il `PannelloBase` cuore dell'applicazione da cui è possibile visualizzare principalmente i gruppi dell'utente e navigare ad altre pagine, come l'elenco degli inviti, dettagli su un gruppo specifico o dell'utente e creazione di un nuovo gruppo.

## Metodi rilevanti
- `ControllerGruppi(SessioneUtente sessioneUtente, Navigatore navigatore): void`: Passa al `navigatore` i metodi necessari per creare la `SchermataHome` e la crea, impostandola come radice della navigazione.
- `popolaListaGruppi(): void`: Recupera le istanze di `Gruppo` a cui partecipa il `profiloLoggato` tramite `gruppoDAO` e delega alla `SchermataHome` il compito di disporre le informazioni di ognuno in un ciclo, quali `nome`, `descrizione`, `dataCreazione` e il numero dei membri, ottenuto tramite conteggio e restituito da `partecipazioneDAO`.
- `gruppoSelezionato(Long idGruppo): void`: 


## Scelte progettuali
- **Utilizzo dei metodi per la navigazione**: Nei metodi di navigazione ad un nuovo pannello deve essere richiamato il metodo apposito di `navigatore`, passando un `Supplier<PannelloBase>` creato al volo all'interno della chiamata al metodo. In questo modo il `navigatore` riceve il riferimento ad un oggetto dotato di un solo metodo (sovrascritto secondo l'interfaccia `Supplier<T>`, il **get()**) che crea quello specifico pannello al quale si desidera navigare, facilitando anche l'operazione per tornare alla schermata precedente (informazioni più dettagliate nella documentazione **'pooNavigatore'**).