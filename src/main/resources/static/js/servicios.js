const usuario = JSON.parse(
    localStorage.getItem("usuario")
);

if (!usuario) {

    window.location.href = "/login.html";
}

if (usuario.rol !== "ADMIN") {

    alert(
        "Solo la administradora puede gestionar servicios"
    );

    window.location.href = "/dashboard.html";
}

const API = "http://localhost:8080/servicios";

document.addEventListener("DOMContentLoaded", () => {

    cargarServicios();

    document
        .getElementById("servicioForm")
        .addEventListener("submit", crearServicio);
});

async function crearServicio(e) {

    e.preventDefault();

    const confirmar = confirm(
        "¿Deseas crear este servicio?"
    );

    if (!confirmar) {
        return;
    }

    const servicio = {

        nombre: document.getElementById("nombre").value,

        descripcion: document.getElementById("descripcion").value,

        duracionMinutos: parseInt(
            document.getElementById("duracion").value
        ),

        precio: parseFloat(
            document.getElementById("precio").value
        ),

        activo: true
    };

    await fetch(API, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(servicio)
    });

    alert("Servicio creado correctamente");

    document.getElementById("servicioForm").reset();

    cargarServicios();
}

async function cargarServicios() {

    const respuesta = await fetch(API);

    const servicios = await respuesta.json();

    const contenedor =
        document.getElementById("listaServicios");

    contenedor.innerHTML = "";

    servicios.forEach(servicio => {

        contenedor.innerHTML += `
        
        <div class="item">

            <strong>${servicio.nombre}</strong>

            <br>

            ${servicio.descripcion}

            <br>

            ${servicio.duracionMinutos} min

            <br>

            $${servicio.precio}

            <br><br>

            <button onclick="eliminarServicio(${servicio.id})">
                Eliminar
            </button>

        </div>

        <hr>
        `;
    });
}

async function eliminarServicio(id) {

    const confirmar = confirm(
        "¿Estás seguro de eliminar este servicio?"
    );

    if (!confirmar) {
        return;
    }

    await fetch(`${API}/${id}`, {

        method: "DELETE"
    });

    alert("Servicio eliminado correctamente");

    cargarServicios();
}