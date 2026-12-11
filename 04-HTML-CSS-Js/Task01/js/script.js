
// 1. AUMENTAR E DIMINUIR FONTE

const botaoAumentar = document.getElementById("aumentar-fonte");
const botaoDiminuir = document.getElementById("diminuir-fonte");

let tamanhoFonte = Number(localStorage.getItem("tamanhoFonte")) || 100;

function atualizarFonte() {
    document.documentElement.style.fontSize = `${tamanhoFonte}%`;

    localStorage.setItem("tamanhoFonte", tamanhoFonte);
}

botaoAumentar?.addEventListener("click", () => {
    tamanhoFonte = Math.min(tamanhoFonte + 10, 200);
    atualizarFonte();
});

botaoDiminuir?.addEventListener("click", () => {
    tamanhoFonte = Math.max(tamanhoFonte - 10, 80);
    atualizarFonte();
});

atualizarFonte();


// 2. ALTO CONTRASTE

const botaoContraste = document.getElementById("alternar-contraste");

let altoContraste = localStorage.getItem("altoContraste") === "true";

function atualizarContraste() {
    document.body.classList.toggle("alto-contraste", altoContraste);

    botaoContraste?.setAttribute("aria-pressed", String(altoContraste));

    localStorage.setItem("altoContraste", String(altoContraste));
}

botaoContraste?.addEventListener("click", () => {
    altoContraste = !altoContraste;
    atualizarContraste();
});

atualizarContraste();


// 3. FILTRO VISUAL DO BANNER

const botaoFiltro = document.getElementById("alternar-filtro");
const imagemBanner = document.getElementById("imagem-banner");

let filtroAtivo = localStorage.getItem("filtroAtivo") === "true";

function atualizarFiltro() {
    imagemBanner?.classList.toggle("filtro-cinza", filtroAtivo);

    botaoFiltro?.setAttribute("aria-pressed", String(filtroAtivo));

    localStorage.setItem("filtroAtivo", String(filtroAtivo));
}

botaoFiltro?.addEventListener("click", () => {
    filtroAtivo = !filtroAtivo;
    atualizarFiltro();
});

atualizarFiltro();


// 4. ANO AUTOMÁTICO DO RODAPÉ

const anoAtual = document.getElementById("ano-atual");

if (anoAtual) {
    anoAtual.textContent = new Date().getFullYear();
}


// 5. FORMULÁRIO DE CONTATO

const formulario = document.getElementById("form-contato");
const mensagemRetorno = document.getElementById("mensagem-retorno");

formulario?.addEventListener("submit", (event) => {
    event.preventDefault();

    formulario.reset();

    if (mensagemRetorno) {
        mensagemRetorno.textContent =
            "Solicitação simulada com sucesso! Nenhum dado foi enviado.";
    }
});

formulario?.addEventListener("input", () => {
    if (mensagemRetorno) {
        mensagemRetorno.textContent = "";
    }
});
