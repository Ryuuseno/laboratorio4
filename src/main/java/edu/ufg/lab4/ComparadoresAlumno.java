package edu.ufg.lab4;

import java.util.Comparator;

/** Criterios de comparacion para ordenar objetos Alumno. */
public class ComparadoresAlumno {

    /** Carnet ascendente. */
    public static final Comparator<Alumno> POR_CARNET =
            (a, b) -> a.getCarnet().compareTo(b.getCarnet());

    /** Apellido ascendente (sin distinguir mayusculas). */
    public static final Comparator<Alumno> POR_APELLIDO =
            (a, b) -> a.getApellido().compareToIgnoreCase(b.getApellido());

    /** Promedio descendente (mayor a menor). */
    public static final Comparator<Alumno> POR_PROMEDIO_DESC =
            (a, b) -> Double.compare(b.getPromedio(), a.getPromedio());

    private ComparadoresAlumno() { }
}
