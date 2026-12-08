package com.conectatec.ui.admin;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Datos de prueba del módulo Administrativo en un solo lugar para que los conteos coincidan entre pantallas.
// TODO: reemplazar por UsuariosService, GruposService y TareasService cuando el servidor esté listo.
public final class DatosPruebaAdmin {

    public static final class Usuario {
        public final int id;
        public final String nombre;
        public final String correo;
        public String rol;
        public boolean activo;
        public final String registro;
        public final String registroTexto;
        public final String ultimoAcceso;
        public final boolean fotoVerificada;
        public final String matricula;
        public final String carrera;
        public final int semestre;

        Usuario(int id, String nombre, String correo, String rol, boolean activo, String registro,
                String registroTexto, String ultimoAcceso, boolean fotoVerificada,
                String matricula, String carrera, int semestre) {
            this.id = id;
            this.nombre = nombre;
            this.correo = correo;
            this.rol = rol;
            this.activo = activo;
            this.registro = registro;
            this.registroTexto = registroTexto;
            this.ultimoAcceso = ultimoAcceso;
            this.fotoVerificada = fotoVerificada;
            this.matricula = matricula;
            this.carrera = carrera;
            this.semestre = semestre;
        }
    }

    public static final class Grupo {
        public final int id;
        public final String nombre;
        public final String materia;
        public final int docenteId;
        public final String codigo;
        public final String creado;
        public boolean activo;
        public final List<Integer> alumnos;
        public final int avisos;

        Grupo(int id, String nombre, String materia, int docenteId, String codigo, String creado,
              boolean activo, int avisos, Integer... alumnos) {
            this.id = id;
            this.nombre = nombre;
            this.materia = materia;
            this.docenteId = docenteId;
            this.codigo = codigo;
            this.creado = creado;
            this.activo = activo;
            this.avisos = avisos;
            this.alumnos = new ArrayList<>(Arrays.asList(alumnos));
        }
    }

    public static final class Actividad {
        public final int id;
        public final String titulo;
        public final String tipo;
        public final String estado;
        public final String fecha;
        public final int grupoId;
        public final String bloque;
        public final String publicada;
        public final int calificadas;
        public final int entregadasSinCalificar;
        public final int calificacionMax;

        Actividad(int id, String titulo, String tipo, String estado, String fecha, int grupoId, String bloque,
                  String publicada, int calificadas, int entregadasSinCalificar) {
            this.id = id;
            this.titulo = titulo;
            this.tipo = tipo;
            this.estado = estado;
            this.fecha = fecha;
            this.grupoId = grupoId;
            this.bloque = bloque;
            this.publicada = publicada;
            this.calificadas = calificadas;
            this.entregadasSinCalificar = entregadasSinCalificar;
            this.calificacionMax = 100;
        }

        public int entregadas() { return calificadas + entregadasSinCalificar; }
    }

    private static final String ISC = "Ing. Sistemas Computacionales";
    private static final String II = "Ing. Informática";

    public static final List<Usuario> USUARIOS = new ArrayList<>(Arrays.asList(
            u(1, "Luis Miguel Ramírez", "luis.ramirez", "ADMIN", true, "10/01/2025", "10 ene 2025", "Hoy, 09:02"),
            u(2, "Carlos Bautista", "carlos.bautista", "DOCENTE", true, "12/03/2025", "12 mar 2025", "Hoy, 08:15"),
            u(3, "Sofía Torres", "sofia.torres", "DOCENTE", true, "14/03/2025", "14 mar 2025", "Ayer, 18:40"),
            u(4, "Ana Ramírez", "ana.ramirez", "DOCENTE", true, "20/03/2025", "20 mar 2025", "Hoy, 07:55"),
            u(5, "Luis Torres", "luis.torres", "DOCENTE", true, "02/04/2025", "2 abr 2025", "Lun, 12:10"),
            u(6, "Patricia Mendoza", "patricia.mendoza", "DOCENTE", true, "15/04/2025", "15 abr 2025", "Hoy, 10:30"),
            u(7, "Jorge Salgado", "jorge.salgado", "DOCENTE", false, "30/04/2025", "30 abr 2025", "12 feb, 11:00"),
            al(8, "María González", "maria.gonzalez", "L19010001", ISC, 6),
            al(9, "Jorge Hernández", "jorge.hernandez", "L19010002", ISC, 6),
            al(10, "Ana Laura Méndez", "ana.mendez", "L19010003", ISC, 6),
            al(11, "Daniela Ortiz", "daniela.ortiz", "L19010005", ISC, 6),
            al(12, "Samuel Vega", "samuel.vega", "L19010006", ISC, 6),
            al(13, "Valeria Castro", "valeria.castro", "L20010011", ISC, 4),
            al(14, "Diego Ruiz", "diego.ruiz", "L20010012", II, 4),
            al(15, "Fernanda Ríos", "fernanda.rios", "L20010013", II, 4),
            al(16, "Ricardo Flores", "ricardo.flores", "L21010021", ISC, 2),
            al(17, "Andrés Morales", "andres.morales", "L21010022", ISC, 2),
            al(18, "Camila Reyes", "camila.reyes", "L21010023", II, 2),
            al(19, "Emilio Santos", "emilio.santos", "L20010014", II, 4),
            al(20, "Regina Ávila", "regina.avila", "L20010015", ISC, 4),
            al(21, "Mateo Guzmán", "mateo.guzman", "L21010024", ISC, 2),
            u(22, "Roberto Sánchez", "roberto.sanchez", "PENDIENTE", true, "28/04/2026", "28 abr 2026", "—"),
            u(23, "Lucía Navarro", "lucia.navarro", "PENDIENTE", true, "27/04/2026", "27 abr 2026", "—"),
            u(24, "Héctor Campos", "hector.campos", "PENDIENTE", true, "25/04/2026", "25 abr 2026", "—")
    ));

    public static final List<Grupo> GRUPOS = new ArrayList<>(Arrays.asList(
            new Grupo(1, "Ingeniería de Software – 6A", "Ingeniería de Software", 2, "TC-9X4P", "01/02/2025", true, 2,
                    8, 9, 10, 11, 12, 13, 14, 15, 16, 17),
            new Grupo(2, "Bases de Datos – 4B", "Bases de Datos", 2, "TC-7K2M", "15/01/2025", true, 1,
                    8, 9, 10, 13, 14, 18, 19, 20),
            new Grupo(3, "Redes de Computadoras – 5C", "Redes de Computadoras", 3, "TC-3R8Q", "20/01/2025", false, 0,
                    14, 15, 16, 17, 18, 19, 20, 21),
            new Grupo(4, "Programación Móvil – 6A", "Programación Móvil", 4, "TC-5M1A", "01/02/2025", true, 3,
                    8, 10, 11, 12, 16, 21),
            new Grupo(5, "Cálculo Integral – 2A", "Cálculo Integral", 5, "TC-2C6B", "20/01/2025", true, 1,
                    16, 17, 18, 21),
            new Grupo(6, "Sistemas Operativos – 4A", "Sistemas Operativos", 6, "TC-8S3D", "18/01/2025", true, 0,
                    13, 14, 15, 19, 20)
    ));

    public static final List<Actividad> ACTIVIDADES = new ArrayList<>(Arrays.asList(
            new Actividad(1, "Proyecto final de semestre", "PROYECTO", "EN_CURSO", "30/05/2026", 1, "Bloque 4 · Proyecto", "01/03/2026", 5, 3),
            new Actividad(2, "Parcial 2", "EXAMEN", "COMPLETADA", "15/04/2026", 2, "Bloque 2 · Modelo relacional", "01/04/2026", 8, 0),
            new Actividad(3, "Práctica de laboratorio 3", "TAREA", "EN_CURSO", "05/05/2026", 3, "Bloque 3 · Enrutamiento", "20/04/2026", 2, 2),
            new Actividad(4, "Diagrama de casos de uso", "TRABAJO", "VENCIDA", "20/04/2026", 1, "Bloque 2 · Requisitos", "06/04/2026", 6, 1),
            new Actividad(5, "Práctica 1: Layouts", "TAREA", "EN_CURSO", "10/05/2026", 4, "Bloque 1 · Fundamentos", "28/04/2026", 2, 2),
            new Actividad(6, "Examen parcial 1", "EXAMEN", "COMPLETADA", "28/02/2026", 4, "Bloque 1 · Fundamentos", "20/02/2026", 6, 0),
            new Actividad(7, "Ejercicios de integrales", "TAREA", "VENCIDA", "18/04/2026", 5, "Bloque 2 · Integración", "08/04/2026", 2, 1),
            new Actividad(8, "Reporte de procesos", "TRABAJO", "EN_CURSO", "12/05/2026", 6, "Bloque 3 · Procesos", "30/04/2026", 1, 1)
    ));

    // Rangos 0–59, 60–79, 80–89 y 90–100 de las calificaciones capturadas (UX-B8)
    public static final int[] CALIFICACIONES_POR_RANGO = {3, 7, 9, 13};

    private DatosPruebaAdmin() {}

    private static Usuario u(int id, String nombre, String correo, String rol, boolean activo,
                             String registro, String registroTexto, String acceso) {
        return new Usuario(id, nombre, correo + "@tecnm.mx", rol, activo, registro, registroTexto, acceso,
                !rol.equals("PENDIENTE"), null, null, 0);
    }

    private static Usuario al(int id, String nombre, String correo, String matricula, String carrera, int semestre) {
        return new Usuario(id, nombre, correo + "@tecnm.mx", "ESTUDIANTE", true, "20/01/2026", "20 ene 2026",
                "Hoy, 07:30", true, matricula, carrera, semestre);
    }

    @Nullable
    public static Usuario usuario(int id) {
        for (Usuario u : USUARIOS) if (u.id == id) return u;
        return null;
    }

    @Nullable
    public static Grupo grupo(int id) {
        for (Grupo g : GRUPOS) if (g.id == id) return g;
        return null;
    }

    @Nullable
    public static Actividad actividad(int id) {
        for (Actividad a : ACTIVIDADES) if (a.id == id) return a;
        return null;
    }

    public static int contarRol(String rol) {
        int n = 0;
        for (Usuario u : USUARIOS) if (u.rol.equals(rol)) n++;
        return n;
    }

    public static List<Usuario> pendientes() {
        List<Usuario> lista = new ArrayList<>();
        for (Usuario u : USUARIOS) if (u.rol.equals("PENDIENTE")) lista.add(u);
        return lista;
    }

    public static int gruposActivos() {
        int n = 0;
        for (Grupo g : GRUPOS) if (g.activo) n++;
        return n;
    }

    public static int contarTipo(String tipo) {
        int n = 0;
        for (Actividad a : ACTIVIDADES) if (a.tipo.equals(tipo)) n++;
        return n;
    }

    public static String docenteDe(Grupo g) {
        Usuario d = usuario(g.docenteId);
        return d == null ? "—" : "Prof. " + d.nombre;
    }

    public static int tareasDe(Grupo g) {
        int n = 0;
        for (Actividad a : ACTIVIDADES) if (a.grupoId == g.id) n++;
        return n;
    }

    public static List<Usuario> alumnosDe(Grupo g) {
        List<Usuario> lista = new ArrayList<>();
        for (int id : g.alumnos) {
            Usuario u = usuario(id);
            if (u != null) lista.add(u);
        }
        return lista;
    }

    // Grupos que imparte un docente o en los que está inscrito un alumno
    public static List<Grupo> gruposDe(Usuario u) {
        List<Grupo> lista = new ArrayList<>();
        for (Grupo g : GRUPOS) {
            if (g.docenteId == u.id || g.alumnos.contains(u.id)) lista.add(g);
        }
        return lista;
    }

    // Resumen del alumno en un grupo: {entregadas, total, calificadas, pendientes}
    public static int[] resumenAlumno(Usuario alumno, Grupo g) {
        int total = Math.max(tareasDe(g), 1) * 6;
        int entregadas = total - (alumno.id % 4);
        int calificadas = entregadas - (alumno.id % 3);
        return new int[]{entregadas, total, calificadas, total - entregadas};
    }
}
