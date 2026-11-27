# Marketplace AI

## Ideea principală
O aplicație web de tip marketplace (în stilul OLX) unde utilizatorii pot vinde și cumpăra rapid diverse produse, având ca funcționalitate centrală generarea completă a unui anunț cu inteligență artificială doar prin încărcarea câtorva poze ale produsului.

## Scopul
Să elimine efortul redactării manuale a anunțurilor și al estimării prețului, oferind o platformă simplă și rapidă unde poți publica un produs în câteva secunde, iar cumpărătorii pot explora, filtra și discuta direct cu vânzătorii.

## Funcții de bază
- **Generare anunț complet din poze cu AI:** încarci una sau mai multe fotografii ale produsului, iar modelul Google Gemini recunoaște articolul și completează automat titlul, categoria, prețul estimat și descrierea de vânzare.
- **Asistent AI pentru descrieri:** opțiune de generare sau rafinare a descrierii pornind de la titlu, categorie și cuvinte cheie.
- **Anunțuri cu poze și vizualizare detaliată (stil OLX):** fiecare anunț include galerie foto, iar la click pe un card se deschid toate detaliile produsului, pozele și acțiunile disponibile.
- **Gestionare anunțuri (CRUD):** publicare, editare și ștergere de anunțuri, cu validarea datelor atât în interfață, cât și pe server.
- **Căutare și filtrare:** filtrare rapidă după titlu, categorie și preț maxim.
- **Chat vânzător–cumpărător:** sistem de mesagerie integrat pe fiecare anunț, cu afișarea conversației în ordine cronologică.
- **Persistență a datelor:** salvarea anunțurilor, mesajelor și fotografiilor pe disc (bază de date relațională H2 și stocare locală pentru imagini).

## Tehnologii folosite
- **Backend:** Java, Spring Boot, Spring Data JPA, RestClient
- **Bază de date:** H2 Database (persistentă pe fișier)
- **Integrare AI:** Google Gemini API (multimodal — text și imagini)
- **Frontend:** HTML, CSS, JavaScript (`fetch` API)
