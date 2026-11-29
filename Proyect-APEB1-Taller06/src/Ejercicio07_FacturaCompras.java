import java.util.Scanner;
/**
 * Ejercicio 07: "Una empresa de comercialización de computadoras realiza el 
 * proceso de venta haciendo un descuento por tipo de cliente:

Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar 
* los siguiente datos:

Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente reporte:

Cliente tipo 1, compra computadora con precio $100"
 * @author NombreAutor
 * @version 1.0
 */
public class Ejercicio07_FacturaCompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        double costo, descuento, total;
        int tipoCliente;
        String reporte = ("REPORTE VENTAS\n");
        for (int i = 1; i <= 7; i++) {
            System.out.println("VENTA" + i);
            System.out.println("Ingrese nombre: ");
            nombre = tcl.nextLine();
            System.out.println("Ingrese costo computadora: ");
            costo = tcl.nextDouble();
            System.out.println("Ingrese el tipo de cliente: ");
            tipoCliente = tcl.nextInt();
            tcl.nextLine();
            if (tipoCliente == 1){
                descuento = costo * 0.10;
            } else if (tipoCliente == 2){
                descuento = costo * 0.25;
            } else{
                descuento = 0;
            }
            total = costo - descuento;
            reporte = reporte + "Cliente tipo " + tipoCliente + ", "
                    + "compra computadora con precio $" + total + "\n";
            System.out.println();
            }
        System.out.println(reporte);
        }
    }
/***
 * EVIDENCIA DEL RUN:
 * run:
VENTA1
Ingrese nombre: 
Juan
Ingrese costo computadora: 
100
Ingrese el tipo de cliente: 
1

VENTA2
Ingrese nombre: 
Maria
Ingrese costo computadora: 
800
Ingrese el tipo de cliente: 
2

VENTA3
Ingrese nombre: 
Carlos
Ingrese costo computadora: 
500
Ingrese el tipo de cliente: 
1

VENTA4
Ingrese nombre: 
Juan 
Ingrese costo computadora: 
450
Ingrese el tipo de cliente: 
3

VENTA5
Ingrese nombre: 
Ana 
Ingrese costo computadora: 
1000
Ingrese el tipo de cliente: 
1

VENTA6
Ingrese nombre: 
Luis
Ingrese costo computadora: 
600
Ingrese el tipo de cliente: 
2

VENTA7
Ingrese nombre: 
Pedro
Ingrese costo computadora: 
900
Ingrese el tipo de cliente: 
3

REPORTE VENTAS
Cliente tipo 1, compra computadora con precio $90.0
Cliente tipo 2, compra computadora con precio $600.0
Cliente tipo 1, compra computadora con precio $450.0
Cliente tipo 3, compra computadora con precio $450.0
Cliente tipo 1, compra computadora con precio $900.0
Cliente tipo 2, compra computadora con precio $450.0
Cliente tipo 3, compra computadora con precio $900.0

BUILD SUCCESSFUL (total time: 1 minute 30 seconds)
 */