# Componente: `package exceptions`

## Ruolo architetturale (EDBC)
Package che raccoglie tutte le eccezioni personalizzate dell'applicativo legate alla logica di business. Le eccezioni vengono lanciate durante i controlli di validazione o le operazioni di dominio e vengono catturate dai **controllers** per notificare gli errori all'utente tramite le schermate.

## Struttura della gerarchia
Di seguito lo schema che rappresenta la differenziazione delle eccezioni, suddivise per natura, così da permettere una gestione degli errori mirata (come la loro raccolta nei *catch*) e suddividerle in ordine logico:
	
	`
	AppException
	├── CampoNonValidoException
	│   └── PasswordInseriteDifferentiException
	└── ProfiloException
	    ├── ProfiloNonTrovatoException
	    ├── UsernameNonDisponibileException
	    └── PasswordErrataException
	`


## Scelte progettuali
- **Natura autoesplicativa:** Ogni eccezione è pensata per avere un nome che identifichi immediatamente il problema specifico, garantendo chiarezza nella lettura del codice e nella comprensione degli errori possibili.
- **Ereditarietà e polimorfismo nella gestione degli errori:** Ogni eccezione estende una classe padre che ne definisce la categoria logica (errori di inserimento formale oppure errori di dominio legati al profilo). Questa gerarchia consente ai **controllers** di sfruttare il polimorfismo nei blocchi *try/catch*, catturando selettivamente singole sottoclassi o intere categorie di eccezioni in base al livello di dettaglio richiesto.