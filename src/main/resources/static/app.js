let idEditare = null;
let listaAnunturi = [];
let idAnuntModal = null;

async function incarcaAnunturi() {
    const titlu = document.getElementById("filtru-cautare").value.trim();
    const categorie = document.getElementById("filtru-categorie").value.trim();
    const pret = document.getElementById("filtru-pret").value.trim();

    const params = new URLSearchParams();
    if (titlu) params.append("cautare", titlu);
    if (categorie) params.append("categorie", categorie);
    if (pret) params.append("pretMax", pret);

    const url = params.toString() ? "/api/anunturi?" + params.toString() : "/api/anunturi";
    const raspuns = await fetch(url);
    const anunturi = await raspuns.json();
    listaAnunturi = anunturi;

    const container = document.getElementById("lista-anunturi");
    container.innerHTML = "";
    if (anunturi.length === 0) container.innerHTML = "<p>Nu există anunțuri</p>";
    else {
        for (const a of anunturi) container.innerHTML += `<div class="card" onclick="deschideModal(${a.id})">
<h3>${a.titlu}</h3>
<div class="pret">${a.pret} RON</div>
<div class="meta">${a.categorie} - ${a.oras} - Vânzător: ${a.vanzator}</div>
<p>${a.descriere}</p>
<div class="actiuni-card">
<button class="btn-sterge" onclick="event.stopPropagation(); stergeAnunt(${a.id})">Șterge</button>
<button class="btn-editeaza" onclick="event.stopPropagation(); incepeEditare(${a.id})">Editează</button>
</div>
</div>
`;
    }

}

async function genereazaDescriereAI() {
    const titlu = document.getElementById("titlu").value.trim();
    const categorie = document.getElementById("categorie").value.trim();
    const detalii = document.getElementById("detalii-ai").value.trim();
    const status = document.getElementById("mesaj-status");
    status.innerHTML = "";
    if (!titlu) {
        status.innerText = "Completează titlul";
        return;
    }
    if (!categorie) {
        status.innerText = "Completează categoria";
        return;
    }
    if (!detalii) {
        status.innerText = "Completează detaliile";
        return;
    }
    const btn = document.getElementById("btn-ai");
    btn.disabled = true;
    btn.innerText = "Se generează...";
    try {
        const raspuns = await fetch("/api/ai/genereaza-descriere", {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify({
                titlu: titlu,
                categorie: categorie,
                detalii: detalii
            })
        })
        if (!raspuns.ok) throw new Error("Serviciul AI este ocupat, încearcă din nou.");
        const data = await raspuns.json();
        document.getElementById("descriere").value = data.descriere;
    } catch (err) {
        document.getElementById("mesaj-status").innerText = err.message;
    } finally {
        btn.disabled = false;
        btn.innerText = "Generează descriere cu AI";
    }
}

async function publicaAnunt() {
    const titlu = document.getElementById("titlu").value.trim();
    const categorie = document.getElementById("categorie").value.trim();
    const pret = document.getElementById("pret").value.trim();
    const oras = document.getElementById("oras").value.trim();
    const vanzator = document.getElementById("vanzator").value.trim();
    const descriere = document.getElementById("descriere").value.trim();

    if (!titlu || !categorie || !pret || Number(pret) <= 0 || !oras || !vanzator || !descriere) {
        document.getElementById("mesaj-status").innerText = "Completează toate câmpurile și pune un preț mai mare ca și 0";
        return
    }

    const esteEditare = idEditare !== null;
    const url = esteEditare ? "/api/anunturi/" + idEditare : "/api/anunturi";
    const metoda = esteEditare ? "PUT" : "POST";

    const raspuns = await fetch(url, {
        method: metoda,
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            titlu: titlu,
            categorie: categorie,
            pret: Number(pret),
            oras: oras,
            vanzator: vanzator,
            descriere: descriere
        })
    })
    if (!raspuns.ok) {
        const err = await raspuns.json();
        document.getElementById("mesaj-status").innerText = err.message || "Verifică datele introduse";
        return;
    }
    anuleazaEditare();
    document.getElementById("mesaj-status").innerText = esteEditare ? "Anunț actualizat cu succes!" : "Anunț publicat cu succes!";
    incarcaAnunturi();
}

async function stergeAnunt(id) {
    if (!confirm("Dorești să ștergi acest anunț?")) return;
    const raspuns = await fetch("/api/anunturi/" + id, {
        method: "DELETE"
    });
    if (!raspuns.ok) {
        alert("Nu s-a putut șterge anunțul.");
        return;
    }
    if (idEditare === id) anuleazaEditare();
    incarcaAnunturi();
}

function incepeEditare(id) {
    document.getElementById("mesaj-status").innerText = "";
    const a = listaAnunturi.find(item => item.id === id);
    if (!a) return;
    idEditare = id;
    document.getElementById("titlu").value = a.titlu;
    document.getElementById("categorie").value = a.categorie;
    document.getElementById("pret").value = a.pret;
    document.getElementById("oras").value = a.oras;
    document.getElementById("vanzator").value = a.vanzator;
    document.getElementById("descriere").value = a.descriere;
    document.getElementById("titlu-formular").innerText = "Editează anunțul";
    document.getElementById("btn-publica").innerText = "Salvează modificările";
    document.getElementById("btn-anuleaza").style.display = "inline-block";
    window.scrollTo({top: 0, behavior: "smooth"});
}

function anuleazaEditare() {
    idEditare = null;
    document.getElementById("titlu").value = "";
    document.getElementById("categorie").value = "";
    document.getElementById("pret").value = "";
    document.getElementById("oras").value = "";
    document.getElementById("vanzator").value = "";
    document.getElementById("descriere").value = "";
    document.getElementById("detalii-ai").value = "";
    document.getElementById("titlu-formular").innerText = "Publică un anunț nou";
    document.getElementById("btn-publica").innerText = "Publică anunț";
    document.getElementById("btn-anuleaza").style.display = "none";
}

function deschideModal(id) {
    const a = listaAnunturi.find(item => item.id === id);
    if (!a) return;
    idAnuntModal = id;
    document.getElementById("modal-titlu").innerText = a.titlu;
    document.getElementById("modal-pret").innerText = a.pret + " RON";
    document.getElementById("modal-descriere").innerText = a.descriere;
    document.getElementById("modal-meta").innerText = `${a.categorie} - ${a.oras} - Vânzător: ${a.vanzator}`;
    document.getElementById("chat-status").innerText = "";
    document.getElementById("modal-anunt").style.display = "flex"
    incarcaMesaje(id);
}

function inchideModal() {
    document.getElementById("modal-anunt").style.display = "none";
    idAnuntModal = null;
}

function inchideModalDinFundal(event) {
    if (event.target.id === "modal-anunt") inchideModal();
}

async function incarcaMesaje(anuntId) {
    const url = "/api/anunturi/" + anuntId + "/mesaje";
    const raspuns = await fetch(url);
    const mesaje = await raspuns.json();
    document.getElementById("lista-mesaje").innerText = "";
    const container = document.getElementById("lista-mesaje");
    if (mesaje.length === 0) container.innerHTML += `<p>Niciun mesaj încă. Fii primul care pune o întrebare!</p>`
    else {
        for (const m of mesaje) {
            container.innerHTML += `
            <div class="mesaj-item">
<div class="mesaj-header">
<strong>${m.expeditor} -> ${m.destinatar}</strong>
<span>${m.dataTrimiterii ? m.dataTrimiterii.replace("T", " ").substring(0, 16) : ""}</span>
</div>
<div>${m.continut}</div>
</div>`;
        }
    }
    container.scrollTop = container.scrollHeight;
}

async function trimiteMesaj() {
    const expeditor = document.getElementById("chat-expeditor").value.trim();
    const continut = document.getElementById("chat-continut").value.trim();
    if (!expeditor || !continut) {
        document.getElementById("chat-status").innerText = "Completează numele și mesajul!";
        return;
    }
    const url = "/api/anunturi/" + idAnuntModal + "/mesaje";
    const raspuns = await fetch(url, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({expeditor, continut})
    })
    if (!raspuns.ok) {
        document.getElementById("chat-status").innerText = "Mesajul nu s-a putut trimite.";
        return;
    }
    document.getElementById("chat-continut").value = "";
    document.getElementById("chat-status").innerText = "";
    incarcaMesaje(idAnuntModal);
}

document.addEventListener("keydown", e => {
    if (e.key === "Escape") inchideModal();
});

incarcaAnunturi();