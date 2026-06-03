const formulario = document.getElementById("registroForm");

formulario.addEventListener("submit", async (e) => {

    e.preventDefault();

    const usuario = {

        nombre: document.getElementById("nombre").value,

        apellido: document.getElementById("apellido").value,

        correo: document.getElementById("correo").value,

        contrasena: document.getElementById("contrasena").value,

        telefono: document.getElementById("telefono").value,

        rol: "CLIENTE",

        estado: "ACTIVO"
    };

    try {

        const respuesta = await fetch(
            "http://localhost:8080/auth/register",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(usuario)
            }
        );

        if (respuesta.ok) {

            document.getElementById("mensaje")
                .innerText = "Usuario registrado correctamente";

            formulario.reset();

        } else {

            document.getElementById("mensaje")
                .innerText = "No fue posible registrar el usuario";

        }

    } catch (error) {

        document.getElementById("mensaje")
            .innerText = "Error al conectar con el servidor";

    }

});