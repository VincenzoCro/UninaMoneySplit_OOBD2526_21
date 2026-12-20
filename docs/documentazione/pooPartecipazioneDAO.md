# Componente: `PartecipazioneDAO`

## Ruolo architetturale (EDBC)
Interfaccia appartenente al livello **DAO** usata per l'accesso ai dati di ogni oggetto `Partecipazione`.

## Responsabilità e collaborazioni
- **Responsabilità principali:** Impone alla classe che si occupa della comunicazione con il **database** di implementare i metodi per il salvataggio e l'estrazione di elementi della classe `Partecipazione`.
- **Classi coinvolte:** La classe `ControllerGruppi` utilizza questa classe. E' implementata dalla classe **DAO** specifica relativa al tipo di **database**. L'applicativo attinge ai dati da un **database SQL**.

## Attributi
Priva di attributi.

## Metodi rilevanti
- `contaMembriGruppo(Gruppo gruppo): int`: Effettua e restituisce il conteggio del numero di membri appartenenti al `Gruppo` passato. Lancia `SQLException`.


## Scelte progettuali
- **Adattabilità**: L'utilizzo di questa interfaccia rende l'applicativo indipendente dal tipo di implementazione del **database** compatibile che contiene i dati di ogni `Partecipazione`. I **controller di business** chiamano i metodi di un oggetto dichiarato con il tipo dell'interfaccia, delegando l'implementazione al **DAO** specifico (nell'applicativo verrà usato un **DAO** per **SQL**). In questo modo si rende agevole la sostituzione del tipo di **database** utilizzato, che consisterebbe semplicemente nel cambiamento della riga di codice che istanzia l'oggetto che implementa questa interfaccia, mentre tutto il resto del codice preesistente resterebbe invariato.