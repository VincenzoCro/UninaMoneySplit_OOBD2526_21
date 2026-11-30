# Documentazione di Progetto

Questa cartella raccoglie tutta la documentazione tecnica, progettuale e metodologica di **UninaMoneySplit**, suddivisa per tipologia.

## Struttura delle cartelle

| Cartella | Contenuto |
| :--- | :--- |
| `documentazione/` | Files di testo contenenti informazioni dettagliate sugli oggetti e funzionalita' del progetto, suddivise per ambito. | 
| `relazione/` | Elementi per la creazione del documento LaTeX, comprese immagini. Da aggiornare in futuro. | 
| `schemi/` | Tutti gli schemi, dagli UML agli schemi logici. |
| `altro/` | Altri elementi informativi, come traccia e guida a git e github

## Regole di inserimento

1. **Posizionamento:** Inserire ogni nuovo elemento esclusivamente nella sottocartella di competenza, evitando file sparsi nella radice di `docs/`.
1. **Nomenclatura:** Nella cartella `documentazione/`, i files devono avere il nome scritto in **lowerCamelCase** e con prefisso "bdd" o "poo" (esempi: pooProfilo; bddProfilo).
3. **File temporanei:** Non caricare file di compilazione LaTeX (`.aux`, `.log`, `.toc`) ne' file temporanei di backup; assicurarsi che siano esclusi dal `.gitignore`.
4. **Aggiornamenti:** Modificare i file tramite branch dedicati secondo convenzione `<tipo>/<numero-issue>-<descrizione-breve>` (esempio: `feature/1-login-utente`) e integrarli nel `main` tramite Pull Request collegando l'issue relativo e utilizzando i labels e types opportuni.