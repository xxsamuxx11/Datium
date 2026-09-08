import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "./styles_pacientes.css";

function FormularioPaciente() {

    const navigate = useNavigate();

    const [nombre, setNombre] = useState("");
    const [apellidos, setApellidos] = useState("");
    const [genero, setGenero] = useState("");
    const [tipoDocumento, setTipoDocumento] = useState("Cedula de Ciudadanía");
    const [documento, setDocumento] = useState("");
    const [fechaNacimiento, setFechaNacimiento] = useState("");
    const [pais, setPais] = useState("");
    const [correo, setCorreo] = useState("");
    const [direccion, setDireccion] = useState("");
    const [telefono, setTelefono] = useState("");

    const registrar = (e) => {
        e.preventDefault();

if (!nombre ||  !apellidos ||!genero ||!documento ||!fechaNacimiento ||!pais ||!correo ||!direccion ||!telefono) {
    alert("Todos los campos son obligatorios");
    return;
}

        fetch("http://localhost:5000/api/pacientes", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                nombre: nombre + " " + apellidos,
                identificacion: parseInt(documento),
                tipo_identificacion: tipoDocumento,
                direccion: direccion,
                telefono: telefono,
                usuario_id: 1,
                correo: correo,
                fecha_nacimiento: fechaNacimiento,
                genero: genero,
                pais_residencia: pais
            })
        })
        .then(response => response.json())
        .then(data => {
            if (data.message) {
                alert("Paciente registrado correctamente");
                navigate("/inicio");
            } else {
                alert("Error al registrar: " + data.error);
            }
        })
        .catch(error => {
            alert("Error de conexion: " + error);
        });
    };

    return (
        <div>
            {/* Header */}
            <header className="pacientes-header">
                <h1>Registrar pacientes</h1>
                <div className="iconos">
                    <span>👤</span>
                    <span>🔔</span>
                    <span>✉️</span>
                </div>
            </header>

            <main>

                {/* Formulario */}
                <section className="formulario-pacientes">
                    <form onSubmit={registrar}>

                        <h2>Informacion personal</h2>

                        <div className="personal-input">
                            <div>
                                <label>Nombres</label>
                                <input
                                    type="text"
                                    placeholder="Nombres"
                                    value={nombre}
                                    onChange={(e) => setNombre(e.target.value)}
                                />
                            </div>

                            <div>
                                <label>Apellidos</label>
                                <input
                                    type="text"
                                    placeholder="Apellidos"
                                    value={apellidos}
                                    onChange={(e) => setApellidos(e.target.value)}
                                />
                            </div>

                            <div>
                                <label>Género</label>
                                <select value={genero} onChange={(e) => setGenero(e.target.value)}>
                                    <option>seleccione</option>
                                    <option>masculino</option>
                                    <option>femenino</option>
                                </select>
                            </div>

                            <div>
                                <label>Tipo de documento</label>
                                <select value={tipoDocumento} onChange={(e) => setTipoDocumento(e.target.value)}>
                                    <option>Cedula de Ciudadanía</option>
                                    <option>Tarjeta de identidad</option>
                                    <option>Cedula extranjera</option>
                                </select>
                            </div>

                            <div>
                                <label>Número de documento</label>
                                <input
                                    type="number"
                                    placeholder="123456789"
                                    value={documento}
                                    onChange={(e) => setDocumento(e.target.value)}
                                />
                            </div>

                            <div>
                                <label>Fecha de nacimiento</label>
                                <input
                                    type="date"
                                    value={fechaNacimiento}
                                    onChange={(e) => setFechaNacimiento(e.target.value)}
                                />
                            </div>

                            <div>
                                <label>Pais de residencia</label>
                                <input
                                    type="text"
                                    placeholder="Colombia"
                                    value={pais}
                                    onChange={(e) => setPais(e.target.value)}
                                />
                            </div>
                        </div>

                        <h2>Informacion de contacto</h2>

                        <div className="contanto-inputs">
                            <div>
                                <label>Correo electronico</label>
                                <input
                                    type="email"
                                    placeholder="juanrd360@gmail.com"
                                    value={correo}
                                    onChange={(e) => setCorreo(e.target.value)}
                                />
                            </div>

                            <div>
                                <label>Dirección</label>
                                <input
                                    type="text"
                                    placeholder="cra...#..-"
                                    value={direccion}
                                    onChange={(e) => setDireccion(e.target.value)}
                                />
                            </div>

                            <div>
                                <label>Telefono</label>
                                <input
                                    type="number"
                                    placeholder="3129239021"
                                    value={telefono}
                                    onChange={(e) => setTelefono(e.target.value)}
                                />
                            </div>
                        </div>

                        <div className="button">
                            <button type="submit">Registrar</button>
                        </div>

                    </form>

                    <div className="enlaces">
                        <a href="#" onClick={() => navigate("/inicio")}>
                            Volver al menu
                        </a>
                        <a href="#">
                            si tienes algun fallo comunicarse con xxsamuxxrm11@gmail.com
                        </a>
                    </div>
                </section>
            </main>
        </div>
    );
}

export default FormularioPaciente;