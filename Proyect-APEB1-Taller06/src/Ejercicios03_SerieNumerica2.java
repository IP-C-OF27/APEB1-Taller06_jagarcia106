import java.util.Scanner;
/**
 * Ejercicio 03: "Realizar un programa Java que permita presentar en pantalla
 * la siguiente secuencia:
5/10
10/12
15/14
20/16
25/18
30/20"
 * @author Jhoel Garcia
 * @version 1.0
 */
public class Ejercicios03_SerieNumerica2 {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int num = 5, denom = 10;
        for (int i = 1; i <= 6; i++) {
        System.out.println(num + "/" + denom );
        num+=5;
        denom+=2;
        }  
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
5/10
10/12
15/14
20/16
25/18
30/20
BUILD SUCCESSFUL (total time: 0 seconds)
 */