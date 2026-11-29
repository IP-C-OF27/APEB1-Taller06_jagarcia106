import java.util.Scanner;
/**
 * Ejercicio 08: "Generar e imprimir la siguiente serie y su sumatoria:
sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)"
 * @author Jhoel Garcia
 * @version 1.0
 */
public class Ejercicio08_SerieNumerica {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double sumatoria = 0;
        String serie = "Sumatoria = ";
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0){
                sumatoria -= (1.0 / i);
                serie += "-(1/" + i + ")";
            } else{
                sumatoria += (1.0 / 1);
                serie += "+(1/" + i + ")";     
            } 
        }
        System.out.println(serie);
        System.out.println("El resultado es: " + sumatoria);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
El resultado es: 3.212698412698413
BUILD SUCCESSFUL (total time: 0 seconds)
 */