# Laboratorio 4 – POO y Estructuras de Datos

Aplicación de consola en Java + Maven que lee `datos/Alumnos.xlsx` con Apache POI,
crea objetos `Alumno` en un `ArrayList` y los ordena con **Selection Sort** usando `Comparator`.

## Requisitos
- JDK 17 o superior
- Apache Maven 3.8+ (o Apache NetBeans, que lo incluye)

## Ejecución
Desde la raíz del proyecto (donde está `pom.xml`):

    mvn compile exec:java -Dexec.mainClass=edu.ufg.lab4.Main

(El Excel se busca en `datos/Alumnos.xlsx`; también se puede indicar otra ruta como argumento.)

En NetBeans: Abrir proyecto → clic derecho → *Run* (ejecutar desde la raíz del proyecto).

## Estructura
| Clase | Responsabilidad |
|---|---|
| Alumno | Datos del estudiante |
| ExcelReader | Lectura con Apache POI |
| ComparadoresAlumno | Comparator: carnet ↑, apellido ↑, promedio ↓ |
| Ordenamiento | Selection Sort manual con Comparator |
| GestionAlumnos | Administra el ArrayList |
| Main | Menú |

## Equipo
Proyecto desarrollado de forma individual por **Brandon Alexis Maravilla Villalta**, quien asumió todos los roles:

| Rol | Responsable |
|---|---|
| Líder – Main y GitHub | Brandon Alexis Maravilla Villalta |
| Clase Alumno (POO) | Brandon Alexis Maravilla Villalta |
| ExcelReader (Apache POI) | Brandon Alexis Maravilla Villalta |
| ComparadoresAlumno | Brandon Alexis Maravilla Villalta |
| Ordenamiento (Selection Sort) | Brandon Alexis Maravilla Villalta |
