const usuario = JSON.parse(
    localStorage.getItem("usuario")
);

if (!usuario) {

    window.location.href = "/login.html";
}

document.getElementById("bienvenida")
    .innerText = `Bienvenida, ${usuario.nombre}`;

if (usuario.rol !== "ADMIN") {

    document.getElementById("btnServicios")
        .style.display = "none";
}

function cerrarSesion() {

    localStorage.removeItem("usuario");

    window.location.href = "/login.html";
}