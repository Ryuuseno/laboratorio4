package edu.ufg.lab4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

/** Administra la coleccion ArrayList y las operaciones sobre ella. */
public class GestionAlumnos {
    private ArrayList<Alumno> alumnos = new ArrayList<>();
    private final ExcelReader lector = new ExcelReader();

    public void importar(String ruta) throws IOException {
        alumnos = lector.leer(ruta);
        System.out.println("Se importaron " + alumnos.size() + " estudiantes desde: " + ruta);
    }

    public boolean estaVacia() {
        return alumnos.isEmpty();
    }

    public void mostrar(String titulo) {
        System.out.println("\n=== " + titulo + " ===");
        System.out.printf("%-9s | %-20s | %-9s | %-27s | %-5s | %s%n",
                "Carnet", "Nombre y apellido", "Edad", "Carrera", "Prom.", "Ingreso");
        System.out.println("-".repeat(95));
        for (Alumno a : alumnos) {
            System.out.println(a);
        }
        System.out.println("Total: " + alumnos.size() + " estudiantes");
    }

    public void ordenar(Comparator<Alumno> criterio, String titulo) {
        Ordenamiento.seleccion(alumnos, criterio);
        mostrar(titulo);
    }
}
