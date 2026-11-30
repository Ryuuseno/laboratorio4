package edu.ufg.lab4;

import java.util.ArrayList;
import java.util.Comparator;

/** Ordenamiento por seleccion (Selection Sort) implementado manualmente. */
public class Ordenamiento {

    public static void seleccion(ArrayList<Alumno> lista, Comparator<Alumno> criterio) {
        int n = lista.size();
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            // Busca el "menor" segun el criterio en la parte aun no ordenada
            for (int j = i + 1; j < n; j++) {
                if (criterio.compare(lista.get(j), lista.get(indiceMenor)) < 0) {
                    indiceMenor = j;
                }
            }
            // Intercambia el menor encontrado con la posicion i
            if (indiceMenor != i) {
                Alumno temporal = lista.get(i);
                lista.set(i, lista.get(indiceMenor));
                lista.set(indiceMenor, temporal);
            }
        }
    }

    private Ordenamiento() { }
}
