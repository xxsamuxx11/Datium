const express = require("express");

const conexion = require("./conexion.js");

const app = express();

const cors = require("cors");
app.use(cors({
    origin: "*",
    methods: ["GET", "POST", "PUT", "DELETE"],
    allowHeaders: ["Content-Type"]
}));

app.use(express.json());

app.post("/api/pacientes", (req, res) => {
    console.log("Datos recibidos:", req.body);

    res.json({ message: "Paciente registrado correctamente" });

    const { nombre, identificacion, tipo_identificacion, direccion, telefono, usuario_id, correo, fecha_nacimiento, genero, pais_residencia  } = req.body;

    const sql = "INSERT INTO paciente (nombre, identificacion, tipo_identificacion, direccion, telefono, usuario_id, correo, fecha_nacimiento, genero, pais_residencia) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    conexion.query(sql, [nombre, identificacion, tipo_identificacion, direccion, telefono, usuario_id, correo, fecha_nacimiento, genero, pais_residencia], (error, resultados) => {
        if (error) {
            console.error(error);
            res.status(500).json({ error: "Error al registrar el paciente" });
        } else {
            res.json({ message: "Paciente registrado correctamente" });
        }
        return res.json({ message: "Paciente registrado correctamente" });
    });
});

app.get("/api/pacientes", (req, res) => {
    const sql = "SELECT * FROM paciente";
    conexion.query(sql, (error, resultados) => {  
        if (error) {
            console.error(error);
            res.status(500).json({ error: "Error al obtener los pacientes" });
        } else {
            res.json(resultados);
        }
    });
});

app.listen(5000, () => {
    console.log("Servidor escuchando en el puerto 5000");
});