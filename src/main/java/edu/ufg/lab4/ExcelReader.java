package edu.ufg.lab4;

import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/** Lee el archivo Excel con Apache POI y lo convierte en objetos Alumno. */
public class ExcelReader {

    public ArrayList<Alumno> leer(String rutaArchivo) throws IOException {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        DataFormatter formatter = new DataFormatter(); // convierte cualquier celda a texto

        // try-with-resources: cierra el libro automaticamente
        try (Workbook libro = WorkbookFactory.create(new File(rutaArchivo))) {
            Sheet hoja = libro.getSheetAt(0);

            // i = 1 -> se salta la fila 0, que contiene los encabezados
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null || filaVacia(fila, formatter)) {
                    continue;
                }
                try {
                    Alumno a = new Alumno(
                            texto(fila, 0, formatter),                       // carnet (DataFormatter evita "2023001.0")
                            texto(fila, 1, formatter),                       // nombre
                            texto(fila, 2, formatter),                       // apellido
                            (int) numero(fila, 3),                           // edad
                            texto(fila, 4, formatter),                       // carrera
                            numero(fila, 5),                                 // promedio
                            (int) numero(fila, 6));                          // anioIngreso
                    alumnos.add(a);
                } catch (NumberFormatException e) {
                    System.out.println("Fila " + (i + 1) + " omitida: dato numerico invalido.");
                }
            }
        }
        return alumnos;
    }

    private String texto(Row fila, int columna, DataFormatter formatter) {
        return formatter.formatCellValue(fila.getCell(columna)).trim();
    }

    /** Lee una celda numerica (o texto numerico) sin depender del idioma del sistema. */
    private double numero(Row fila, int columna) {
        Cell celda = fila.getCell(columna);
        if (celda == null) {
            throw new NumberFormatException("celda vacia");
        }
        if (celda.getCellType() == CellType.NUMERIC) {
            return celda.getNumericCellValue();
        }
        return Double.parseDouble(celda.toString().trim().replace(',', '.'));
    }

    private boolean filaVacia(Row fila, DataFormatter formatter) {
        for (int c = 0; c < 7; c++) {
            if (!texto(fila, c, formatter).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
