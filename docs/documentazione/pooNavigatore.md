# Componente: <Navigatore>

## Ruolo architetturale (EDBC)
Controller specializzato per la navigazione di pannelli di tipo `PannelloBase`. Rende più agevole potenziali aggiornamenti della navigazione e riduce problemi di dipendenza tra i controllers che gestiscono la logica di business dell'applicativo.

## Responsabilità e collaborazioni
- **Responsabilità principali:** Piuttosto che conservare riferimenti a pannelli che potrebbero essere obsoleti in un determinato momento, la classe si occupa di ricordare i metodi necessari alla creazione degli stessi, permettendo di creare pannelli aggiornati all'occorrenza e con i riferimenti corretti ai controllers di business tramite l'utilizzo di chiamate a una pila/coda (**double-edged queue**) di `Supplier<PannelloBase>`. L'impiego di questa classe neutralizza ambiguità di navigazione tramite metodi che impostano una schermata radice e per tornare alla schermata precedente.
- **Classi coinvolte:** Ad ogni avvio dell'applicativo corrisponde un'unica istanza di questa classe, il cui riferimento viene passato vicendevolmente tra i **controllers di business** che utilizzano i suoi metodi.

## Attributi
- `mainFrame`: il riferimento all'unica istanza di MainFrame creata all'inizio dell'esecuzione. Il navigatore ne necessita per creare e affiggere i pannelli durante la navigazione.
- `cronologia`: una double-edged queue di Supplier di PannelloBase, implementata tramite un'array dinamico circolare, utilizzato principalmente come uno **stack (LIFO)** contenente elementi di tipo `Supplier<PannelloBase>`, che implementano l'interfaccia `Supplier<T>` per immagazzinare metodi per la creazione di pannelli (dettagli in scelte progettuali).

## Metodi rilevanti
- `impostaSchermataRadice(Supplier<PannelloBase>)`: pulisce `cronologia` ed imposta una schermata base chiamando `navigaA` da cui inizia la navigazione e con cui è possibile ritornare tramite il metodo `tornaIndietro()`.
- `navigaA(Supplier<PannelloBase>)`: aggiunge il supplier alla pila, di fatto conservando le istruzioni per creare il pannello, crea un pannello sfruttando le stesse istruzioni chiamando il metodo get() del supplier e aggiorna `mainFrame` mostrando il pannello.
- `tornaIndietro()`: permette di risalire alla schermata radice. Se `cronologia` contiene almeno due elementi, elimina il suo ultimo elemento, che contiene le istruzioni per creare il pannello corrente, analizza il precedente che contiene le istruzioni per creare il pannello precedente e le sfrutta per creare il pannello aggiornato.

## Scelte progettuali
- L'implementazione di `cronologia` tramite `ArrayDeque` rende operazioni come inserimento in testa e in coda rapide grazie ai riferimenti a testa e coda, eliminando operazioni di shifting. L'array gestisce le sue posizioni circolarmente, e all'inserimento di un elemento in coda viene sempre aggiornato il riferimento alla coda tramite incremento, mentre all'inserimento in testa viene effettuato un decremento dell'indirizzo e inserito l'elemento. Qualora in una delle operazioni di inserimento, i riferimenti a testa e coda coincidessero, la JVM provede a espandere l'array, creandone uno nuovo più capiente e copiando i vecchi elementi nello stesso.
- L'interfaccia `Supplier<T>` richiede che le classi che la implementano effettuino l'**override** del metodo get(), che deve restituire un elemento di tipo T. Questa caratteristica viene sfruttata dall'applicativo per conservare in una pila i **metodi** per creare pannelli. Un `Supplier<PannelloBase>` è dunque una classe creata (e istanziata) al volo durante la chiamata ai metodi che la richiedono e che contiene il metodo per creare un pannello, ovvero get(). Questo sistema permette di eliminare dipendenze tra controllers e migliorare la struttura di navigazione del programma, semplificando la navigazione inversa (col metodo `tornaIndietro()`) e permettendo future aggiunte e rimozioni di GUI o cambiamenti di flusso di navigazione più agevoli.