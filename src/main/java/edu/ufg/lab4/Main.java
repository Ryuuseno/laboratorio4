package edu.ufg.lab4;

import java.io.IOException;
import java.util.Scanner;

/** Menu principal de la aplicacion de consola. */
public class Main {
    private static final String RUTA_EXCEL = "datos/Alumnos.xlsx";

    public static void main(String[] args) {
        // Permite pasar otra ruta como argumento: java ... Main otra/ruta.xlsx
        String ruta = args.length > 0 ? args[0] : RUTA_EXCEL;
        GestionAlumnos gestion = new GestionAlumnos();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n===== GESTION DE ALUMNOS =====");
            System.out.println("1. Importar estudiantes desde Excel");
            System.out.println("2. Mostrar estudiantes importados");
            System.out.println("3. Ordenar por carnet (ascendente)");
            System.out.println("4. Ordenar por apellido (ascendente)");
            System.out.println("5. Ordenar por promedio (descendente)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            if (opcion >= 2 && opcion <= 5 && gestion.estaVacia()) {
                System.out.println("Primero debe importar los estudiantes (opcion 1).");
                continue;
            }

            switch (opcion) {
                case 1:
                    try {
                        gestion.importar(ruta);
                    } catch (IOException e) {
                        System.out.println("Error al leer el Excel: " + e.getMessage());
                    }
                    break;
                case 2:
                    gestion.mostrar("ESTUDIANTES IMPORTADOS");
                    break;
                case 3:
                    gestion.ordenar(ComparadoresAlumno.POR_CARNET, "ORDENADOS POR CARNET (ASC)");
                    break;
                case 4:
                    gestion.ordenar(ComparadoresAlumno.POR_APELLIDO, "ORDENADOS POR APELLIDO (ASC)");
                    break;
                case 5:
                    gestion.ordenar(ComparadoresAlumno.POR_PROMEDIO_DESC, "ORDENADOS POR PROMEDIO (DESC)");
                    break;
                case 6:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcion != 6);
        sc.close();
    }
}
