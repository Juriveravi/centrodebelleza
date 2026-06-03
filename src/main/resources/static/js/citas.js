const usuario = JSON.parse(
    localStorage.getItem("usuario")
);

if (!usuario) {

    window.location.href = "/login.html";
}

const API_CITAS = "http://localhost:8080/citas";
const API_SERVICIOS = "http://localhost:8080/servicios";

document.addEventListener("DOMContentLoaded", () => {

    cargarServicios();

    cargarCitas();

    document
        .getElementById("citaForm")
        .addEventListener("submit", crearCita);
});

async function cargarServicios() {

    const respuesta = await fetch(API_SERVICIOS);

    const servicios = await respuesta.json();

    const select =
        document.getElementById("servicio");

    select.innerHTML = "";

    servicios.forEach(servicio => {

        select.innerHTML += `
            <option value="${servicio.id}">
                ${servicio.nombre}
            </option>
        `;
    });
}

async function crearCita(e) {

    e.preventDefault();

    const confirmar = confirm(
        "¿Deseas agendar esta cita?"
    );

    if (!confirmar) {
        return;
    }

    const cita = {

        clienteId: usuario.id,

        servicioId: parseInt(
            document.getElementById("servicio").value
        ),

        fechaHoraInicio:
            document.getElementById("fechaHora").value
    };

    const respuesta = await fetch(API_CITAS, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(cita)
    });

    if (respuesta.ok) {

        alert("Cita registrada correctamente");

        document.getElementById("citaForm").reset();

        cargarCitas();

    } else {

        const mensaje = await respuesta.text();

        alert(
            mensaje || "No fue posible registrar la cita"
        );
    }
}

async function cargarCitas() {

    const respuesta = await fetch(API_CITAS);

    const citas = await respuesta.json();

    const contenedor =
        document.getElementById("listaCitas");

    contenedor.innerHTML = "";

    citas.forEach(cita => {

        contenedor.innerHTML += `
        
        <div class="item">

            <strong>
                ${cita.codigoReserva}
            </strong>

            <br>

            ${cita.estado}

            <br>

            ${cita.fechaHoraInicio}

            <br><br>

            <button
                onclick="cancelarCita(${cita.id})">
                Cancelar
            </button>

        </div>

        <hr>
        `;
    });
}

async function cancelarCita(id) {

    const confirmar = confirm(
        "¿Estás seguro de cancelar esta cita?"
    );

    if (!confirmar) {
        return;
    }

    await fetch(
        `${API_CITAS}/${id}/cancelar`,
        {
            method: "PATCH"
        }
    );

    alert("Cita cancelada correctamente");

    cargarCitas();
}