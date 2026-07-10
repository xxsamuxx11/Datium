package com.mycompany.datium;

import com.mycompany.datium.dao.usuarioDAO;
import com.mycompany.datium.dao.pacienteDAO;
import com.mycompany.datium.modelo.usuario;
import com.mycompany.datium.modelo.paciente;
import com.mycompany.datium.dao.PersonalMedicoDAO;
import com.mycompany.datium.modelo.PersonalMedico;
import com.mycompany.datium.dao.HistorialMedicoDAO;
import com.mycompany.datium.modelo.HistorialMedico;
import com.mycompany.datium.dao.InformesDAO;
import com.mycompany.datium.modelo.Informes;
import com.mycompany.datium.dao.ResultadosDAO;
import com.mycompany.datium.modelo.Resultados;
import com.mycompany.datium.dao.SubidaExamenDAO;
import com.mycompany.datium.modelo.SubidaExamen;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

public class Datium {
    public static void main(String[] args) throws Exception {

        usuarioDAO dao = new usuarioDAO();
        pacienteDAO daoP = new pacienteDAO();
        InformesDAO daoI = new InformesDAO();
        PersonalMedicoDAO daoM = new PersonalMedicoDAO();
        ResultadosDAO daoR = new ResultadosDAO();


        // ── REGISTRAR PACIENTE CARLOS ─────────────────────────────
        // 1. Crear usuario
        usuario u = new usuario();
        u.setusuario("carlos");
        u.setcontraseña("abc123");
        u.setrol("paciente");
        dao.insertar(u);

        // 2. Obtener id usando los mismos datos
        usuario usuarioCreado = dao.login(u.getusuario(), u.getcontraseña());

        if (usuarioCreado != null) {
            paciente p = new paciente();
            p.setNombre("Carlos Lopez");
            p.setIdentificacion(12345678);
            p.setTipoIdentificacion("CC");
            p.setDireccion("Calle 5 # 10-20");
            p.setTelefono("3212268993");
            p.setCorreo("carlos@email.com");
            p.setUsuarioId(usuarioCreado.getidUsuario());
            daoP.insertar(p);
            System.out.println("Carlos registrado correctamente");
        }

        // ── REGISTRAR PACIENTE JUAN ───────────────────────────────
        usuario u2 = new usuario();
        u2.setusuario("juan");
        u2.setcontraseña("123abc");
        u2.setrol("paciente");
        dao.insertar(u2);

        usuario usuarioCreado2 = dao.login(u2.getusuario(), u2.getcontraseña());

        if (usuarioCreado2 != null) {
            paciente p2 = new paciente();
            p2.setNombre("Juan Garcia");
            p2.setIdentificacion(87654321);
            p2.setTipoIdentificacion("CC");
            p2.setDireccion("Calle 10 # 5-30");
            p2.setTelefono("3109876543");
            p2.setCorreo("juan@email.com");
            p2.setUsuarioId(usuarioCreado2.getidUsuario());
            daoP.insertar(p2);
            System.out.println("Juan registrado correctamente");
        }

        // ── CONSULTAR TODOS LOS USUARIOS ──────────────────────────
        System.out.println("\n── USUARIOS ──");
        List<usuario> usuarios = dao.consultarTodos();
        for (usuario us : usuarios) {
            System.out.println("Usuario: " + us.getusuario() + " - Rol: " + us.getrol());
        }

        // ── CONSULTAR TODOS LOS PACIENTES ─────────────────────────
        System.out.println("\n── PACIENTES ──");
        List<paciente> pacientes = daoP.consultarTodos();
        for (paciente pac : pacientes) {
            System.out.println("Paciente: " + pac.getNombre() + " - Correo: " + pac.getCorreo());
        }
        

        usuario u3 = new usuario();
        u3.setusuario("dra.ana");
        u3.setcontraseña("med123");
        u3.setrol("medico");
        dao.insertar(u3);

        usuario usuarioMedico = dao.login(u3.getusuario(), u3.getcontraseña());

        if(usuarioMedico != null){
            PersonalMedico m = new PersonalMedico();
            m.setNombre("Ana Gomez");
            m.setIdentificacion("20000001");
            m.setTelefono("3109876543");
            m.setCorreo("ana@clinica.com");
            m.setEspecialidad("Medicina General");
            m.setUsuarioId(usuarioMedico.getidUsuario());
            daoM.insertar(m);
            System.out.println("Medico registrado correctamente");
        }

        System.out.println("\n── MEDICOS ──");
        List<PersonalMedico> medicos = daoM.consultarTodos();
        for(PersonalMedico med : medicos){
            System.out.println("Medico: " + med.getNombre() + " - " + med.getEspecialidad());
        }
        HistorialMedicoDAO daoH = new HistorialMedicoDAO();

        HistorialMedico h = new HistorialMedico();
        h.setObservaciones("Paciente con presion alta");
        h.setResultados("Tension arterial 140/90");
        h.setInformes("Se recomienda reposo");
        h.setExamenesId(0);
        h.setPacienteId(1);

        daoH.insertar(h);
        System.out.println("Historial registrado correctamente");

        System.out.println("\n── HISTORIAL ──");
        List<HistorialMedico> historiales = daoH.consultarTodos();
        for(HistorialMedico hist : historiales){
            System.out.println("Historial: " + hist.getObservaciones());
        }
        
        int idHistorial = historiales.get(0).getIdHistorial();

        Informes i = new Informes();
        i.setFecha(LocalDate.now());
        i.setContenido("Informe de control mensual sin novedades");
        i.setHistorialId(idHistorial);
        daoI.insertar(i);
        System.out.println("Informe registrado correctamente");

        System.out.println("\n── INFORMES ──");
        List<Informes> listaInformes = daoI.consultarTodos();
        for (Informes inf : listaInformes) {
            System.out.println("Informe: " + inf.getFecha() + " - " + inf.getContenido());
        }
        

        Resultados r = new Resultados();
        r.setTipoExamen("Hemograma");
        r.setFecha(LocalDateTime.now());
        r.setContenido("Valores dentro del rango normal");
        r.setHistorialId(idHistorial);

        daoR.insertar(r);
        System.out.println("Resultado registrado correctamente");

        System.out.println("\n── RESULTADOS ──");
        List<Resultados> listaResultados = daoR.consultarTodos();
        for(Resultados res : listaResultados){
            System.out.println("Resultado: " + res.getTipoExamen() + " - " + res.getFecha());
        }
        SubidaExamenDAO daoS = new SubidaExamenDAO();

       List<PersonalMedico> listaMedicos = daoM.consultarTodos();
       int idMedico = listaMedicos.get(0).getMedicoId();

        SubidaExamen s = new SubidaExamen();
        s.setTipoExamen("Hemograma");
        s.setFecha(LocalDate.now());
        s.setMedicoId(idMedico);

        daoS.insertar(s);
        System.out.println("Subida de examen registrada correctamente");

        System.out.println("\n── SUBIDA EXAMENES ──");
        List<SubidaExamen> listaSubidas = daoS.consultarTodos();
        for(SubidaExamen sub : listaSubidas){
            System.out.println("Examen: " + sub.getTipoExamen() + " - Fecha: " + sub.getFecha());
        }
        
       
        
        
    }
}