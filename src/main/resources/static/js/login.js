const formulario = document.getElementById("loginForm");

formulario.addEventListener("submit", async (e) => {

    e.preventDefault();

    const login = {

        correo: document.getElementById("correo").value,

        contrasena: document.getElementById("contrasena").value
    };

    try {

        const respuesta = await fetch(
            "http://localhost:8080/auth/login",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(login)
            }
        );

        if (respuesta.ok) {

            const usuario = await respuesta.json();

            localStorage.setItem(
                "usuario",
                JSON.stringify(usuario)
            );

            window.location.href =
                "/dashboard.html";

        } else {

            document.getElementById("mensaje")
                .innerText = "Correo o contraseña incorrectos";

        }

    } catch (error) {

        document.getElementById("mensaje")
            .innerText = "Error al conectar con el servidor";

    }

});