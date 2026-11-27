/**
 * Este programa lee un entero positivo que representa el aforo máximo de una sala, y si es cero volverá a solicitarlo. Después leerá movimientos de entrada y salida de la habitación 
 * mientras no se supere el aforo máximo o el usuario así lo decida. 
 * Si el valor es positivo, entrarán esas personas si caben en la sala, sino se mostrará un aviso y no se alterará el aforo.
 * Si es negativo, saldrán esas personas si no son más de las que hay dentro, si lo son se mostrará un aviso y no se alterará el aforo.
 * Al final se mostrará un resumen que muestra cuantas personas han quedado dentro, el total de movimientos válidos, y si se ha quedado llena o no.
 * 
 * Fecha: 20261126
 * @author: Julia Amorós
 */

import java.util.Scanner;

public class ControlAforo {
    public static void main ( String[] args ) {
        Scanner sc = new Scanner ( System.in );
        int aforoMaximo, movimiento, sumaPersonas = 0, totalMovimientos = 0;
        final int CENTINELA = 0;

        // lectura del aforo máximo
        do {
            System.out.print("Introduce un entero positivo: ");
            aforoMaximo = sc.nextInt();
        } while ( aforoMaximo <= 0 );

        // lecturas de movimientos
        do {
            System.out.print("Introduce el movimiento a entrar o salir: ");
            movimiento = sc.nextInt();

            if (movimiento > 0 ) {
                if ( sumaPersonas + movimiento <= aforoMaximo ) {
                    sumaPersonas += movimiento;
                    totalMovimientos++;
                } else 
                    System.out.println("AVISO: No es posible introducir esta cantidad debido al aforo.");
            } else if ( movimiento < 0 ) {
                movimiento *= -1;
                if ( movimiento <= sumaPersonas  ) {
                    sumaPersonas -= movimiento;
                    totalMovimientos++;
                } else 
                    System.out.println("AVISO: No es posible introducir esta cantidad debido al aforo.");
            }
        } while ( sumaPersonas < aforoMaximo && movimiento != CENTINELA );

        // resumen final
        System.out.println("Quedan " + sumaPersonas + " personas dentro de la sala.");
        System.out.println("Hay un total de " + totalMovimientos + " movimientos validos registrados.");
        
        if ( sumaPersonas == aforoMaximo )
            System.out.println("La sala ha quedado llena.");
        else
            System.out.println("La sala no ha quedado llena.");
    }
}