import java.util.Scanner;
/**
 * Ejercicio 06: "Reporte de notas: Generar un programa Java que permita 
 * ingresar 4 estudiantes; por cada uno de ellos ingresar el nombre del
 * estudiante, el promedio de ciclo. Presentar el siguiente reporte

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1	        10	        Aprobado
Estudiante 2	        6.9	        Reprobado
Estudiante 3	        7	        Aprobado
Estudiante 4	        5	        Reprobado
Atención: con base al valor del promedio, usted debe asignar en cada registro el 
* ESTADO de: Aprobado o Reprobado. (Nota: se reprueba cuando la nota es menor
* a 7 pts.)
"
 * @author Jhoel Garcia
 * @version 1.0
 */
public class Ejercicio06_ReporteNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, estado;
        double promedio;
        String reporte = ("NOMBRE DEL ESTUDIANTE\tPROMEDIO\tESTADO\n");
        for (int i = 1; i <= 4; i++) {
            System.out.println("Datos del estudiante " + i);
            System.out.println("Ingrese nombre: ");
            nombre = tcl.nextLine();
            System.out.println("Ingrese el promedio: ");
            promedio = tcl.nextDouble();
            tcl.nextLine();
            if (promedio < 7){
                estado = "Reprobado";
            } else{
                estado = "Aprobado";                
            }
            reporte = reporte + nombre + "\t\t" + promedio + "\t\t" + estado + 
                    "\n";
            System.out.println();
        }
        System.out.println(reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Datos del estudiante 1
Ingrese nombre: 
Jhoel Garcia
Ingrese el promedio: 
10

Datos del estudiante 2
Ingrese nombre: 
Antony Solano
Ingrese el promedio: 
6.9

Datos del estudiante 3
Ingrese nombre: 
Santiago Sanchez
Ingrese el promedio: 
7

Datos del estudiante 4
Ingrese nombre: 
Daniel Samaniego
Ingrese el promedio: 
5

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Jhoel Garcia		10.0		Aprobado
Antony Solano		6.9		Reprobado
Santiago Sanchez		7.0		Aprobado
Daniel Samaniego		5.0		Reprobado

BUILD SUCCESSFUL (total time: 47 seconds)
 */