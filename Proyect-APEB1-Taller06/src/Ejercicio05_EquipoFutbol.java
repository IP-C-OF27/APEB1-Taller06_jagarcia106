import java.util.Scanner;
/**
 * Ejercicio 05: "Generar una solución que permita ingresar jugadores de 
 * fútbol; por cada jugador se debe solicitar:

Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
Se debe imprimir el siguiente reporte (usar una cadena de acumulación):

Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87"
 * @author Jhoel Garcia
 * @version 1.0
 */

public class Ejercicio05_EquipoFutbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String NombreJugador, posicion, opcion, reporte = "Listado Jugadores";
        int edad, contador = 0;
        double estatura, sumaEdades = 0, sumaEstatura = 0;
        double promedioEdad, promedioEstatura;
        boolean bandera = true;
        while(bandera){
            contador ++;
            System.out.println("INGRESO JUGADOR" + contador);
            System.out.println("Ingrese nombre jugado:" );
            NombreJugador = tcl.nextLine();
            System.out.println("Ingrese posición: ");
            posicion = tcl.nextLine();
            System.out.println("Ingrese edad: ");
            edad = tcl.nextInt();
            System.out.println("Ingrese la estatura: ");
            estatura = tcl.nextDouble();
            tcl.nextLine();
            sumaEdades =  sumaEdades + edad;
            sumaEstatura = sumaEstatura + estatura;
            reporte = reporte + contador + ". " + NombreJugador + " -" + posicion +
                    "-, edad " + edad + ", estatura " + estatura + "\n";
            System.out.println("\nDesea ingresar otro jugador ");
            opcion = tcl.nextLine();
            if (opcion.equalsIgnoreCase("no")) {
                bandera = false;
            }
            System.out.println();
        }
            promedioEdad = sumaEdades / contador;
            promedioEstatura = sumaEstatura / contador;
            reporte = reporte + String.format("Promedio de edades:  %.1f\n", promedioEdad);
        reporte = reporte + String.format("Promedio de estaturas: %.2f\n", promedioEstatura);
            System.out.println(reporte);         
        }
    }
/***
 * EVIDENCIA DEL RUN:
 * run:
INGRESO JUGADOR1
Ingrese nombre jugado:
Alexander Dominguez
Ingrese posici�n: 
Arquero
Ingrese edad: 
32
Ingrese la estatura: 
1.95

Desea ingresar otro jugador 
si

INGRESO JUGADOR2
Ingrese nombre jugado:
Xavier Arreaga
Ingrese posici�n: 
Defensa
Ingrese edad: 
24
Ingrese la estatura: 
1.85

Desea ingresar otro jugador 
si

INGRESO JUGADOR3
Ingrese nombre jugado:
Moises Caicedo
Ingrese posici�n: 
Mediocentro 
Ingrese edad: 
19
Ingrese la estatura: 
1.88

Desea ingresar otro jugador 
si

INGRESO JUGADOR4
Ingrese nombre jugado:
Angel Mena
Ingrese posici�n: 
Delantero
Ingrese edad: 
32
Ingrese la estatura: 
1.75

Desea ingresar otro jugador 
si

INGRESO JUGADOR5
Ingrese nombre jugado:
Michael Estrada
Ingrese posici�n: 
Delantero
Ingrese edad: 
27
Ingrese la estatura: 
1.93

Desea ingresar otro jugador 
no

Listado Jugadores1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moises Caicedo -Mediocentro -, edad 19, estatura 1.88
4. Angel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87

BUILD SUCCESSFUL (total time: 2 minutes 16 seconds)

 */