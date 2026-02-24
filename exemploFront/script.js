document.addEventListener("DOMContentLoaded", () => {
    const botao = document.getElementById("btnTema")

    botao.addEventListener("click", () => {
        const body = document.body;

        body.classList.toggle("light");
        body.classList.toggle("dark");

    })
})