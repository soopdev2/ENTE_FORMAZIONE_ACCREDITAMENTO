# Task: bando_index.jsp — solo Bootstrap Italia

## Plan
- [x] Backup pagina originale (temp)
- [x] Riscrittura: solo componenti standard Bootstrap Italia (card, accordion, alert, progress, modal)
- [x] Rimozione riferimenti Metronic/JS mancanti (bando_index.js) e CSS esterni custom (global.css, ita.min.css)
- [x] CSS custom solo inline nella pagina
- [x] Alert convertiti ad alert standard Bootstrap Italia
- [x] JS inline: submitfor, confirmrem, confirmRemConvenzioni, confirmSendConvenzione, confirmsend, controlladataBando
- [x] Fix action invio convenzione: Operazioni?action=sendConvenzioni (era inesistente "inviaconvenzione")
- [x] Fix eliminazione convenzione: form nascosto Operazioni?action=eliminaconv
- [x] Rimozione modali dead-code: confirmcanc, confirmremDef, confirmremAllegatoC2 (+form f5MOD2), myModal
- [x] Verifica: scriptlet invariato vs backup, nessun riferimento esterno custom, id duplicati rimossi

## Review
Testo finale: 2414 righe (originale 2616), scriptlet 1-279 IDENTICO al backup.

Verifiche automatiche superate:
- Div 114/114, form 15/15, scriptlet `<%`/`%>` 165/165: blocchi bilanciati.
- Nessun riferimento runtime a global.css, ita.min.css, utility.js, bando_index.js, assets/pages/, Metronic (restano solo in un commento esplicativo + link navbar legittimo a bando_index.jsp).
- Nessun `it-send`, `inviaconvenzione`, `confirmcanc`, `confirmremDef`, `confirmremAllegatoC2`, `myModal`, `f5MOD2`, `APPEND_MARKER`.
- Nessun id letterale duplicato; nessun BOM (file inizia con `<%--`).
- Ogni id/modale/form referenziato dal JS inline esiste (f5DONLA/f6DONLB generati dal loop come nell'originale).

Scelte/bugfix rispetto all'originale:
- icone `it-send` → `it-arrow-right` (assente in sprites.svg).
- `icon-white` su bottoni outline/secondary → `icon-primary` (era invisibile).
- `presString.equals("In attesa")` (mai vero) → classe di stato calcolata.
- Duplicato `id="fsendb"` rimosso (inviadomanda non legge il param del bottone).
- Form convenzione ridenominato `fsendconv`; eliminazione via form nascosto `fremconv` con `tipodoc`.
- Modale `confirmUploadPdf` sostituisce il `confirm()` nativo; pulsanti conferma collegati in `DOMContentLoaded`.
- Form name passati a confirmremAllegatoA/B usati per il submit (fallback f5DONLA/f6DONLB).

Pendente: compilazione/test a runtime con Maven (non eseguita).

## Aggiornamento: rimozione completa CSS custom
- Eliminato l'intero blocco `<style>` (120 righe): nessun CSS custom nella pagina (2300 righe totali).
- Sostituzioni con sole classi Bootstrap Italia/comuni:
  - `.step-number` (+`.completed`) → `badge rounded-pill p-2` + `text-bg-success`/`text-bg-primary`
  - `.step-status` → `text-nowrap fw-semibold` (utility standard)
  - `<main>` → `<main class="flex-grow-1">` per il footer sticky (utility standard)
- Rimaste solo: `bootstrap-italia.min.css` + Google Fonts Titillium Web (font del design system).
- Scriptlet 1-279 ancora IDENTICO; bilancio div/form/JSP invariato (114/114, 15/15, 165/165).
- Nota: il frammento condiviso `Bootstrap2024/index/menu/head.jsp` contiene ancora classi custom (`profile-avatar*`, `profile-area-label`, `profile-dropdown-head`) e attributi `style=`: ora inerti su questa pagina finché non lo si allinea.

## Restyle "ente_formazione" (solo classi BI comuni)
Riferimento: `C:\Users\Salvatore\Desktop\ENTE_FORMAZIONE\src\main\webapp\page\admin\dashboard.jsp` e `video\statistiche.jsp`.
- Shell: `<main class="container py-5 flex-grow-1">`, titolo `<h2>` + `text-muted`.
- Card: `card shadow-sm`, `card-body p-4`, titoli `text-uppercase`.
- Blocchi statistiche (convenzione): tile `card bg-light border-0` con label `small text-uppercase fw-semibold` e valore `h3 fw-bold`.
- Percentuali rifatte: numero grande `display-6 fw-bold` + label, barra `progress` senza testo dentro (width dinamica via style, come da doc BI).
- Convenzione: progress dentro tile "Avanzamento" con % a destra.
- Pulsanti: `text-uppercase` uniforme; icone `icon-sm me-2`; CTA invio/convenzione con `border-success`.
- `sectionConferma`: `style="opacity..."` → utility `opacity-50 pe-none`; JS aggiornato con `classList.remove`.
- Badge step più compatti; stato documento nascosto su mobile (`d-none d-md-inline-flex`).
- Rimosso `stateClass` inutilizzato dopo il restyle del titolo step.
- Verifica finale: scriptlet 1-279 IDENTICO; div 126/126, form 15/15, JSP 165/165; nessun `<style>`/`global.css`/mojibake; nessun id duplicato.
- Nota IDE: durante il lavoro NetBeans ha ripristinato il link `global.css` nell'head; rimosso di nuovo e verificato.



## Abbellimento accordion (solo classi BI)
- Intestazione ridisegnata: numero in `badge rounded-pill fs-6 px-2 text-bg-light text-primary border`, titolo `flex-grow-1 text-start fw-semibold`, stato come badge colorato (`text-bg-success`/`text-bg-warning`/`text-bg-danger`) con `text-uppercase d-none d-md-inline-block`.
- Rimossi i badge-icone di stato; centratura verticale garantita da `align-items-center gap-3` sul button.
- Convenzione: "Presente" verde / "Da caricare" rosso.
- Domanda: nuova variabile `badgeClass` (PRESENTE -> success, IN ATTESA -> warning, altrimenti danger); rimosse `iconId` e `statusClass` ormai inutilizzate.
- Body: descrizione `text-muted mb-3`; icone dei pulsanti uniformate a `icon icon-sm me-2`.
- Verifica: scriptlet 1-279 IDENTICO; div 126/126, form 15/15, JSP 161/161; graffe 77/77 e tonde 228/228 nei scriptlet; nessun `<style>`/`global.css`/mojibake; 2342 righe; 2 soli `style=` (width progress bar).
## Restyle faq.jsp (stesso stile di bando_index)
- Head: rimossi global.css e ita.min.css; restano solo ootstrap-italia.min.css + Google Fonts Titillium Web.
- Shell allineata: <main class="container py-5 flex-grow-1">, titolo <h2> + 	ext-muted.
- Card: card-body p-4, titolo elenco 	ext-uppercase, badge conteggio 	ext-bg-primary.
- Accordion come bando_index: numero pill neutro, titolo lex-grow-1 text-start, data 	ext-muted small, stato 	ext-bg-success (Approvata) / 	ext-bg-warning (In attesa); rimossi icone di stato e ccordion-icon-left.
- Ricerca: #noFaqResults ora usa d-none; JS passa da style.display a classList.toggle("d-none", ...), zero style=.
- Rimossi riferimenti 404 (ssets/soop/js/utility.js, ssets/pages/scripts/custom/faq.js) e TinyMCE duplicato (faq_add.jsp lo carica da solo); rimosso onclick="dismiss(...)" (basta data-bs-dismiss).
- Ripristinata funzione emovefaq() inline via etch("Operazioni?action=deletefaq&idfaq=...") (prima il file JS mancante la rendeva inutilizzabile).
- menu/menuR3.jsp (usato solo da faq.jsp) riscritto con 
av nav-pills Bootstrap Italia.
- Verifica: div 35/35, JSP 49/49, graffe 22/22, nessun style=/<style>/mojibake/BOM.
- Nota IDE: NetBeans ha risalvato una versione del buffer reintroducendo global.css e riformattando; rimossa di nuovo e verificato. Ricontrollare dopo ogni salvataggio dall'IDE.
## Restyle faq_add.jsp (nuova regola: tenere global.css)
- Pagina riscritta: conteneva tag <script> rotti e markup Bootstrap 4/Metronic; ora solo `bootstrap-italia.min.css` + `global.css` + Google Fonts Titillium Web (`ita.min.css` rimosso).
- Card `shadow-sm` con `card-body p-4`, titolo `h5 text-uppercase` e icona dinamica plus/pencil; alert BI per errore e per avviso pubblicazione FAQ.
- Form invariato (`Operazioni?action=addfaq|editfaq`) con hidden username/tipo/idfaq; validazione `checkfaq()` inline (titolo + risposta se admin).
- Rimossi jQuery 1.10, TinyMCE, DataTables, Select2 e script inesistenti; nessun `style=`/`<style>`.
- BOM rimosso (file inizia con `<%-`).
- Verifica: div 13/13, form 1/1, JSP 36/36, graffe 12/12.
- Policy: `global.css` e' l'unico CSS custom ammesso e va incluso nelle pagine.
- Nota: bando_index.jsp e faq.jsp erano stati ripuliti prima di questa regola e non includono global.css; da valutare se rimetterlo.
## Fancybox faq_add: doppia X di chiusura
- In `faq.jsp` la config fancybox combinava `buttons: ["close"]` + `toolbar: true` + `smallBtn: true` (due controlli di chiusura).
- Rimossi `buttons` e impostato `toolbar: false`, mantenendo `smallBtn: true`: ora c'e' una sola X.
- Confermato `global.css` presente in faq.jsp (nuova policy).
## Restyle bando_reg.jsp (pagina registrazione)
- Nessuna logica paziente/caregiver presente (verificato: 0 occorrenze).
- Head: rimosso ita.min.css, rimosso blocco <style>, rimossi script 404 (Registration.js, jscontrolli.js, validate.min.js, bando_reg.js); restano bootstrap-italia.min.css + global.css + Google Fonts + jQuery/Select2 (CDN) + reCAPTCHA.
- Shell: body `d-flex flex-column min-vh-100`; rimosso wrapper Metronic (it-page-wrapper/it-maincontainer/it-container/container my-4) e la riga vuota; ora `<main class="container py-5 flex-grow-1">`.
- Modal: errore (btn danger text-uppercase), conferma (titolo text-uppercase, testo text-muted, SI btn-primary, NO btn-outline-secondary).
- Titolo `h2 text-uppercase`, avviso alert-info con h5 alert-heading, stato bando come alert-success/alert-warning.
- Form: `form-group` -> `mb-4`; label `form-label fw-semibold`; select `form-control` (rimosso it-select border); rimosso dead code (loop Java vuoto) e onchange verso funzioni inesistenti (fieldNoEuro/fieldNoEuroMail); placeholder "...." rimossi.
- Privacy: blocco `form-check` con label; rimosso `<b style="margin-left:5px;">`.
- Submit: `btn btn-primary text-uppercase` con `icon icon-sm icon-white me-2`.
- Aggiunta inline `submitfor()` (token reCAPTCHA v3 + submit) al posto di bando_reg.js mancante; `RECAPTCHA_KEY` esposto in head.
- global.css: aggiunte regole Select2 allineate ai controlli BI (sostituiscono lo <style> rimosso).
- Verifica: div 46/46, form 1/1, main 1/1, JSP 119/119, graffe 96/96, tonde 260/260; 0 style=/ita.min/mojibake/BOM; icone sprite verificate.
## Restyle bando_repag.jsp (Home report/statistiche)
- Rimossi: BOM, ita.min.css, blocco FANCYBOX (con <script> malformato), script 404 assets/soop/js/utility.js, body class residuo `page-sidebar-closed`.
- Navbar: rimossi wrapper container-fluid, aria-controls errato, icona/anchor residui; icone burger/close ora `icon icon-white`/`icon icon-danger`.
- Shell: <main class="container py-5 flex-grow-1">; titolo <h2 class="text-uppercase">Home</h2> (rimosso h3.page-title non BI e colonna vuota con style inline).
- Card: `card shadow-sm`, `card-body p-4`, titolo `h2.h5 card-title text-uppercase`; hr senza style inline.
- Icona Excel: sprite `it-excel` inesistente -> `it-file-sheet`; aggiunta regola `.icon-circle` in global.css (classe non presente in BI).
- Verifica: div 20/20, nav/main/body/head 1/1, JSP 37/37, graffe 7/7; 0 style=/ita.min/fancybox/mojibake/BOM; 164 righe.
## bando_repag.jsp - restyle card e icone
- Rimossa classe BI `card-teaser` (forzava `.card-body{padding:0}`, causa principale dell'aspetto scadente).
- Card report ridisegnate: layout verticale con icona circolare, valore grande `report-value`, etichetta `report-label` in maiuscoletto.
- Excel card: gradiente verde `report-card-excel`, icona `it-file-sheet` in cerchio bianco (`icon-success`).
- Effetti hover (sollevamento + ombra) e nuovo `.report-icon` con fallback background primario.
- Fix: onclick applicato solo quando manca il link (prima andava in doppio con href).
- Verifica: div 19/19, a 5/5, JSP 34/34, graffe 5/5; 0 style=/card-teaser.
## bando_repag.jsp - fix definitivo card
- Rimosso `href="#"` (salto a inizio pagina) e l`onclick` submit verso form inesistenti (`form<codice>` non esistono nel progetto): ora la card e` cliccabile solo se esiste un link reale, tramite `stretched-link`.
- Fallback lato server: icona `it-chart-line` e colore `bg-primary` se il DB restituisce valori vuoti (evita cerchi vuoti).
- CSS: rimosse le regole `.report-link`; stile spostato su `.report-card .card-body`; `.report-value a` eredita il colore.
- Card Excel: usa `stretched-link` dentro la card (niente anchor esterno).
- Verifica: div 19/19, a 5/5, JSP 38/38, graffe 7/7; 0 report-link/href=#/style=.
## Restyle bando_visdoc.jsp (Consultazione domande)
- Pagina riscritta da zero: la versione precedente era rotta (tag <script src="</script> malformati, script inesistenti assets/soop/* e assets/pages/scripts/custom/bando_visdoc.js, modal fuori dal <body>, attributi BS4 data-toggle/data-dismiss).
- Head: solo bootstrap-italia.min.css + global.css + Google Fonts + DataTables (Bootstrap 5) da CDN; rimossi ita.min.css, fancybox e jQuery 1.10.
- Shell BI: body d-flex flex-column min-vh-100, main container py-5 flex-grow-1, navbar con icone colorate e aria-controls corretto.
- Ricerca: card con form `row g-3`; date con input `type=date` + hidden nel formato dd/mm/yyyy atteso dal backend (conversione in preparaDate()).
- Esito: il vecchio modal `#myModal4` sostituito da alert BI (success/danger) in cima alla pagina.
- Tabella: BI `table table-striped table-hover` in wrapper responsive; ripopolata via DataTables + AJAX `Query?tipo=1` (dataSrc aaData, 9 colonne, filtri su tfoot, lingua IT) perche' il JS custom era mancante.
- Modal azione convertiti a BI (caricadocumento, scartamodal2, accettamodal) con btn-close/data-bs-dismiss; ripristinate inline setAccettaDomanda/setRigettaDomanda/setCaricaDocumento/ctrlMotivo/ctrlProt/dismiss/mostraModal.
- Verifica: tag bilanciati, JSP 45/45, graffe 57/57; 0 ita.min/style=/assets/soop/assets/pages/mojibake/BOM; CRLF; 508 righe.
- Nota: i pulsanti azione generati dal servlet Query usano icone FontAwesome non presenti (resta il testo); i link fancyBoxRaf (bando_visdocall/updoc) ora navigano normalmente.
## Restyle faq_1.jsp (FAQ Soggetto Attuatore)
- Pagina riscritta sul modello della faq.jsp gia' sistemata, preservando la logica `tipo` (nav a 3 voci HOME/CONSULTAZIONE/FAQ se tipo=1, altrimenti 2 voci HOME/FAQ) e i pulsanti admin inline (Modifica/Elimina) visibili solo se tipo=1.
- Rimossi: BOM, ita.min.css, attributo residuo page-sidebar-closed, script malformati (blocchi <script src="</script>), fancybox/jQuery 1.10 duplicati, bootstrap-show-modal.js, TinyMCE, select2/dataTables inutilizzati, custom faq_1.js e utility.js (404).
- Head: solo bootstrap-italia.min.css + global.css + Google Fonts + fancybox 3.5.7 (CSS/JS da CDN) + jQuery 3.7.1 (necessario per fancybox).
- Shell BI: body d-flex flex-column min-vh-100, main container py-5 flex-grow-1, navbar con icone colorate e aria-controls=navbar-E corretto.
- Esito: il vecchio modal BS4 (data-toggle/data-dismiss, btn blue) sostituito da modal BI auto-mostrato (#myModal4) con icona check/warning.
- Ricerca: card con input-group + icona; elenco FAQ in card con accordion (badge numero, data, badge stato faq-status Approvata/In attesa); stato con data di approvazione mantenuto nel body solo per tipo=1.
- removefaq() inline (window.confirm + fetch Operazioni?action=deletefaq) e dismiss rimosso (data-bs-dismiss).
- Verifica: tag bilanciati, JSP 55/55, graffe 50/50, tonde 123/123; 0 ita.min/style=/assets/soop/assets/pages/tinymce/data-toggle/mojibake/BOM; CRLF; 879 righe.
## FAQ: pulsanti + fix fancybox (faq_1.jsp e faq.jsp)
- Pulsanti Modifica/Elimina spostati dal blocco sopra la domanda a un footer dentro la risposta (accordion-body), con riga separatrice (border-top) e stato a sinistra: "Approvata in data X" / "In attesa di risposta" (solo tipo=1).
- Restyling pulsanti: Modifica = `btn btn-sm btn-primary` con icona bianca; Elimina = `btn btn-sm btn-outline-danger` con icona rossa (icon-primary/icon-danger/icon-white per forzare il colore, dato che `.icon` non eredita currentColor in BI).
- In faq.jsp il pulsante Modifica ora apre faq_add.jsp in fancybox (data-fancybox data-type=iframe), come gia' in faq_1.jsp.
- Fix fancybox (radice): page_ok.html (destinazione dei redirect addfaq/editfaq) ora chiude la fancybox del documento padre e ricarica la pagina tramite script (window.parent.jQuery.fancybox.getInstance() -> close() -> location.reload()), con try/catch e guardia window.parent!==window (nessun effetto se aperta standalone, es. flusso annulla domanda).
- Verifica: tag bilanciati, faq_1.jsp JSP 53/53 graffe 49/49, faq.jsp JSP 53/53 graffe 49/49; 0 style=/ita.min/mojibake/BOM; CRLF.
## FAQ: alert invece della pagina del servlet + chiusura fancybox
- Obiettivo: dopo salvataggio/modifica di una FAQ non mostrare piu' page_ok.html dentro la fancybox, ma un alert sulla pagina FAQ e chiudere la fancybox.
- faq_add.jsp: submit intercettato in AJAX (fetch POST urlencoded, compatibile con getRequestValue/getRequestValueTiny) invece del POST classico; rimossi onsubmit inline. In caso di successo il servlet fa 302 a page_ok.html e la risposta finale ha url con page_ok.html -> la pagina invia window.parent.postMessage("faq-saved", origin). In caso di errore naviga la fancybox verso faq_add.jsp?esito=ko.
- faq.jsp e faq_1.jsp: listener window "message" (con controllo event.origin) che chiude la fancybox (jQuery.fancybox.close()) e ricarica con ?esito=okfaq. removefaq ora ricarica con ?esito=okfaqdel.
- faq.jsp e faq_1.jsp: esito non piu' mostrato in modale (#myModal4 rimosso) ma come alert BI dismissibile in cima al contenuto; aggiunti esiti okfaq ("La FAQ e' stata salvata correttamente.") e okfaqdel ("La FAQ e' stata eliminata correttamente.").
- page_ok.html mantiene lo script di chiusura fancybox + reload come fallback (se JS disabilitato o AJAX non disponibile).
- Verifica: faq_1.jsp JSP 52/52 graffe 50/50 tonde 122/122; faq.jsp idem; faq_add.jsp JSP 36/36 graffe 29/29 tonde 75/75; 0 myModal4/onsubmit/MODALE ESITO residui, 0 style=/ita.min/mojibake/BOM; CRLF.
## FAQ: modal di conferma per l'eliminazione (faq.jsp e faq_1.jsp)
- Sostituito il window.confirm() nativo con un modal BI (#deleteFaqModal, modal-dialog-centered) con icona warning, testo "Sei sicuro di voler eliminare questa FAQ? L'operazione non e' reversibile." e pulsanti Annulla (btn-outline-secondary) / Elimina (btn-danger).
- removefaq(id) ora salva l'id in pendingDeleteFaqId e apre il modal; la conferma (btn #deleteFaqConfirm) esegue confermaEliminaFaq() che chiude il modal ed esegue la fetch deletefaq (successo -> reload con ?esito=okfaqdel).
- Modal inserito dopo </main> in entrambe le pagine; binding del pulsante di conferma in DOMContentLoaded.
- Verifica: faq_1.jsp e faq.jsp JSP 51/51, graffe 54/54, tonde 131/131; 0 window.confirm/style=/mojibake/BOM; un solo #deleteFaqModal e #deleteFaqConfirm per pagina; CRLF.- Fix URL esito: in faq.jsp e faq_1.jsp, all'avvio (DOMContentLoaded) il parametro "esito" viene rimosso dall'URL con history.replaceState, cosi' l'alert viene mostrato una sola volta e non ricompare al refresh (l'URL resta pulito: faq_1.jsp / faq.jsp).