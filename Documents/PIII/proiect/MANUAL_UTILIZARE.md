# Manual de Utilizare — Aplicație Marketplace

## 1. Prezentare generală

Aplicația **Marketplace** este o platformă web de anunțuri de mică publicitate (în stil OLX), care permite utilizatorilor să publice, să caute, să editeze și să șteargă anunțuri, să comunice prin mesaje direct pe pagina fiecărui anunț și să genereze automat descrieri folosind inteligența artificială (**Google Gemini**).

**Funcționalități principale:**
* Publicarea, editarea și ștergerea anunțurilor.
* Generarea automată a descrierii anunțului pe baza câtorva cuvinte cheie, cu ajutorul Google Gemini AI.
* Căutarea și filtrarea dinamică a anunțurilor după categorie, preț maxim și alte criterii.
* Vizualizarea detaliilor complete într-o fereastră modală și sistem de chat persistent între cumpărător și vânzător.
* Salvarea permanentă a datelor într-o bază de date locală (H2 persistentă pe fișier).

---

## 2. Cerințe și pornirea aplicației

### Cerințe de sistem
* **Java Development Kit (JDK):** versiunea 17 sau mai nouă.
* **Maven:** inclus prin wrapper-ul proiectului (`mvnw` / `mvnw.cmd`).
* **Browser web modern:** Google Chrome, Mozilla Firefox, Microsoft Edge sau Safari.
* **Conexiune la internet:** necesară exclusiv pentru funcția de generare a descrierii cu AI.

### Configurare locală (prima rulare)
Deoarece cheia API pentru Google Gemini este confidențială și nu este inclusă în repository-ul GitHub, creează fișierul `src/main/resources/application.properties` cu următorul conținut:

```properties
spring.datasource.url=jdbc:h2:file:./data/marketplace
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
gemini.api.key=CHEIA_TA_GEMINI_AICI
```

### Pornirea serverului
1. Deschide proiectul în **IntelliJ IDEA** și rulează clasa `MarketplaceApplication.java` (sau execută comanda `.\mvnw.cmd spring-boot:run` în terminal, din rădăcina proiectului).
2. Așteaptă până când în consolă apare mesajul că serverul a pornit pe portul **8080**.
3. Deschide browserul și accesează adresa: `http://localhost:8080`.

![img.png](imagini/img.png)

---

## 3. Ghid de utilizare a funcționalităților

### 3.1. Publicarea unui anunț nou
1. În secțiunea de sus a paginii (**Formular anunț**), completează câmpurile obligatorii:
   * **Titlu** (ex.: *Bicicletă MTB 29 inch*)
   * **Categorie** (ex.: *Sport*, *Electronice*, *Auto* etc.)
   * **Preț** (valoare numerică pozitivă)
   * **Oraș** (ex.: *Timișoara*)
   * **Vânzător** (numele persoanei care publică anunțul)
   * **Descriere** (textul complet al anunțului)
2. Apasă butonul **Publică anunț**.
3. Anunțul este validat și salvat în baza de date, iar cardul corespunzător apare imediat în lista de mai jos, fără reîncărcarea paginii.

### 3.2. Generarea descrierii cu Inteligență Artificială (AI)
Dacă nu vrei să redactezi descrierea manual:
1. Completează cel puțin **Titlul** și **Categoria** anunțului.
2. În câmpul dedicat detaliilor pentru AI, introdu câteva cuvinte cheie separate prin virgulă.
3. Apasă butonul **Generează descriere cu AI**.
4. Așteaptă 2–3 secunde până când serverul primește răspunsul de la Google Gemini. Textul generat va fi completat automat în caseta **Descriere**, unde îl poți modifica înainte de publicare.

![img.png](imagini/img2.png)

### 3.3. Căutarea și filtrarea anunțurilor
1. Deasupra listei de anunțuri se află **bara de filtrare**.
2. Introdu unul sau mai multe criterii (de exemplu: categorie sau preț maxim).
3. Apasă butonul **Filtrează** pentru a afișa doar anunțurile care respectă toate condițiile selectate.
4. Pentru a reveni la lista completă, golește câmpurile de filtrare și apasă din nou **Filtrează**.

### 3.4. Vizualizarea detaliilor și chat-ul cu vânzătorul
1. Dă click pe orice card din lista de anunțuri pentru a deschide **fereastra modală de detalii**.
2. În partea superioară sunt afișate informațiile complete ale anunțului (titlu, preț, categorie, oraș, vânzător și descrierea integrală).
3. În secțiunea **Mesaje / Chat** din partea inferioară poți vedea conversația anterioară și poți trimite un mesaj nou:
   * Introdu numele tău în câmpul de cumpărător/expeditor.
   * Scrie mesajul dorit și apasă **Trimite mesaj**.
   * Mesajul apare imediat în conversație cu data și ora serverului, fiind salvat permanent pentru acel anunț.
4. Pentru a închide fereastra de detalii, apasă butonul de închidere (**X**), tasta **`Esc`** sau dă click în afara ferestrei.

![img.png](imagini/img3.png)

### 3.5. Editarea unui anunț existent
1. Pe cardul anunțului pe care dorești să îl modifici, apasă butonul **Editează**.
2. Formularul din partea de sus a paginii se completează automat cu datele actuale ale anunțului.
3. Modifică informațiile dorite (de ex. prețul sau descrierea).
4. Apasă **Salvează modificările** pentru a actualiza anunțul, sau **Anulează** pentru a renunța la editare.

### 3.6. Ștergerea unui anunț
1. Pe cardul anunțului dorit, apasă butonul **Șterge**.
2. Confirmă acțiunea în fereastra de dialog afișată de browser.
3. Anunțul și toate mesajele asociate din chat sunt șterse definitiv din baza de date, iar lista se actualizează automat.

---

## 4. Rezolvarea problemelor frecvente

| Problemă întâlnită | Cauză probabilă | Soluție |
|---|---|---|
| Aplicația nu pornește (`Port 8080 already in use`) | O altă instanță a serverului rulează deja pe portul 8080. | Oprește procesul anterior din IntelliJ sau schimbă portul în `application.properties` (`server.port=8081`). |
| Butonul **Generează descriere cu AI** returnează eroare | Lipsa conexiunii la internet, cheie API lipsă/invalidă sau limită de cereri atinsă. | Verifică valoarea `gemini.api.key` din `application.properties` și conexiunea la internet; descrierea poate fi scrisă oricând manual. |
| Formularul nu permite publicarea anunțului | Unul dintre câmpurile obligatorii este gol sau prețul introdus nu este valid. | Completează toate câmpurile cerute și verifică ca prețul să fie un număr pozitiv. |
| Modificările nu dispar după repornirea serverului | Comportament normal — baza H2 este configurată persistent pe fișier. | Dacă dorești resetarea completă a datelor, oprește serverul și șterge folderul local `data/`. |
