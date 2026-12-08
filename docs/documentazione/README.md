# Linee Guida Stesura Testi (Relazione)

Questa cartella raccoglie i testi descrittivi delle componenti di **Basi di Dati (`bdd`)** e **Programmazione Object-Oriented (`poo`)**, che verranno poi impaginati nella relazione finale in LaTeX.

## Regole di scrittura
1. **Formato file:** Usare esclusivamente l'estensione `.md` (es. `bddProfilo.md`, `pooProfilo.md`).
2. **Stile:** Scrivere in terza persona impersonale (es. *"Il sistema verifica..."*, evitare *"Noi abbiamo fatto..."*).
3. **Formattazione:** Usare solo titoli Markdown (`#`, `##`, `###`), elenchi puntati (`-`), **grassetto** per i termini chiave e `backtick` per nomi di classi, metodi, attributi e tabelle SQL.
4. **Riferimenti a figure:** Per richiamare un diagramma o uno screenshot, inserire su una riga dedicata:
   `[FIGURA: nome_file.png | Didascalia: Breve descrizione della figura]`

---

## Template 1: File Basi di Dati (`bdd<Entita>.md`)

```markdown
# Entità / Tabella: <NomeEntita>

## Descrizione e ruolo nel dominio
Breve descrizione del significato dell'entità nel dominio applicativo e delle sue principali relazioni con le altre entità.

## Specifica degli attributi
| Attributo | Tipo SQL | Vincoli | Descrizione |
| :--- | :--- | :--- | :--- |
| `id_esempio` | `SERIAL` / `INTEGER` | `PRIMARY KEY` | Identificativo univoco dell'istanza. |
| `nome_campo` | `VARCHAR(50)` | `NOT NULL, UNIQUE` | Descrizione del campo e del suo formato. |

## Vincoli di integrità e regole aziendali
- Eventuali vincoli non esprimibili direttamente nel modello ER (es. controlli su date, stati ammessi, trigger o vincoli `CHECK`).

## Operazioni principali
- Elenco delle interrogazioni o operazioni di manipolazione principali che coinvolgono questa tabella.
```

---

## Template 2: File Programmazione OO (`poo<ClasseOModulo>.md`)

```markdown
# Componente: <NomeClasse>

## Ruolo architetturale (EDBC)
Indicare a quale livello appartiene (`Entity`, `Boundary`, `Control`, `DAO`) e quale problema risolve.

## Responsabilità e collaborazioni
- **Responsabilità principali:** Cosa fa questa classe.
- **Classi coinvolte:** Con quali altre classi interagisce (es. il Controller chiama `ProfiloDAO` e aggiorna `SchermataAccesso`).

## Attributi
- `nomeAttributo`: Descrizione del ruolo dell'attributo.

## Metodi rilevanti
- `nomeMetodo()`: Descrizione sintetica di input, comportamento e valore restituito o eccezioni lanciate.

## Scelte progettuali
- Motivazione delle scelte tecniche adottate (es. uso di `char[]` per le password, pattern Singleton/Factory, gestione delle eccezioni personalizzate).
```