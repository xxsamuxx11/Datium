import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import "./resultados.css";

function Resultados() {
    const navigate = useNavigate();
    const [resultados, setResultados] = useState([]);

    useEffect(() => {
        fetch("http://localhost:5001/api/resultados", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ historial_id: 7 })
        })
        .then(response => response.json())
        .then(data => setResultados(data))
        .catch(error => console.log("Error: " + error));
    }, []);

    return (
        <>
            {/* Header */}
            <header className="resultados-header">
                Resultados de examenes
            </header>

            {/* Main */}
            <main>
                <section>
                    <h3 className="titulo_resultados">proximos resultados</h3>

                    {/* Contenedor de resultados */}
                    <div className="contenedor_resultados">
                        {resultados.length === 0 ? (
                            <p>No hay resultados disponibles</p>
                        ) : (
                            resultados.map((r, i) => (
                                <article key={i}>
                                    <h4>Resultado {i + 1}</h4>
                                    <p>Examen: {r.tipo_examen}</p>
                                    <p>Fecha: {r.fecha ? r.fecha.substring(0, 10) : ""}</p>
                                    <p>Contenido: {r.contenido}</p>
                                </article>
                            ))
                        )}
                    </div>

                    {/* Enlaces */}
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
        </>
    );
}

export default Resultados;
