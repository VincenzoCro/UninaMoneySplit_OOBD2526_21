# Componente: `<ProfiloDAO>`

## Ruolo architetturale (EDBC)
Interfaccia appartenente al livello **DAO** usata per l'accesso ai dati di ogni oggetto `Profilo`.

## Responsabilità e collaborazioni
- **Responsabilità principali:** Impone alla classe che si occupa della comunicazione con il **database** di implementare i metodi per il salvataggio e l'estrazione di elementi della classe `Profilo`.
- **Classi coinvolte:** I **controllers di business** utilizzano questa classe. E' implementata dalla classe **DAO** specifica relativa al tipo di **database**. L'applicativo attinge ai dati da un **database SQL**.

## Attributi
Priva di attributi.

## Metodi rilevanti
- `getProfiloByUsername(String username): Profilo`: Restituisce l'oggetto `Profilo` corrispondente alla stringa `username` passata. Se non esiste una tale istanza, restituisce **null**. Lancia `SQLException`.
- `salvaProfilo(Profilo nuovoProfilo): void`: Riceve un elemento `Profilo` e lo salva nel **database**. Lancia `SQLException`.


## Scelte progettuali
- **Adattabilità**: L'utilizzo di questa interfaccia rende l'applicativo indipendente dal tipo di implementazione del **database** compatibile che contiene i dati di ogni `Profilo`. I **controller di business** chiamano i metodi di un oggetto dichiarato con il tipo dell'interfaccia, delegando l'implementazione al **DAO** specifico (nell'applicativo verrà usato un **DAO** per **SQL**). In questo modo si rende agevole la sostituzione del tipo di **database** utilizzato, che consisterebbe semplicemente nel cambiamento della riga di codice che istanzia l'oggetto che implementa questa interfaccia, mentre tutto il resto del codice preesistente resterebbe invariato.