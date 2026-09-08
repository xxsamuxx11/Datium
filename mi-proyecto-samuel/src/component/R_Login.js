import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "./styiles.css";

function Login() {

    const [usuario, setUsuario] = useState("");
    const [contrasena, setContrasena] = useState("");
    const navigate = useNavigate();

    const manejarLogin = (e) => {
        e.preventDefault();

        if (usuario === "" || contrasena === "") {
            alert("Todos los campos son obligatorios");
            return;
        }

        fetch("http://localhost:4000/api/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ user: usuario, password: contrasena })
        })
        .then(response => response.json())
        .then(data => {
            console.log(data);
            if (data.message) {
                alert("Bienvenido " + usuario);
                navigate("/inicio");
            } else {
                alert("Credenciales incorrectas");
            }
        })
        .catch(error => {
            alert("Error de conexion: " + error);
        });
    };

    return (
        <div className="login-body">
            <header className="login-header">
                <h1>Login</h1>
                <p>Sistema de gestión médica</p>
            </header>

            <div className="contenedor-login">
                <div className="login-logo">
                    <img src="logo.jpg" alt="logo" />
                </div>

                <div className="login-box">
                    <h2>Inicio de sesión</h2>
                    <form onSubmit={manejarLogin}>
                        <label>Usuario</label>
                        <input
                            type="text"
                            placeholder="Ingrese su usuario"
                            value={usuario}
                            onChange={(e) => setUsuario(e.target.value)}
                        />

                        <label>Contraseña</label>
                        <input
                            type="password"
                            placeholder="Ingrese su contraseña"
                            value={contrasena}
                            onChange={(e) => setContrasena(e.target.value)}
                        />

                        <button type="submit">Ingresar</button>
                    </form>

                    <a href="#">Olvidaste la contraseña?</a>
                </div>
            </div>
        </div>
    );
}

export default Login;