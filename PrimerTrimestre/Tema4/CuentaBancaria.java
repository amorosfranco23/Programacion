/**
 * Esta clase almacena cuentas bancarias. Cada una almacena el nombre del titular y el saldo disponible. 
 * Permite crear una cuenta indicando el titular y el saldo inicial, consultar el titular y el saldo, ingresar una cantidad en la cuenta, retirar una cantidad, y transferir una cantidad 
 * desde la cuenta actual a otra cuenta recibida como parametro
 * 
 * Fecha: 20261129
 * @author: Julia Amoros
 */

public class CuentaBancaria  {
    String nombreTitular;
    double saldo;

    CuentaBancaria( String nombreTitular, double saldo ) {
        this.nombreTitular = nombreTitular;
        this.saldo = saldo;
    }

    String getNombreTitular () {
        return nombreTitular;
    }
    double getSaldo () {
        return saldo;
    }

    boolean ingresarCantidad ( double cantidad ) {
        if ( cantidad > 0 ) {
            saldo += cantidad;
            return true;
        } else 
            return false;
    }
    boolean retirarCantidad ( double cantidad ) {
        if ( saldo >= cantidad && cantidad > 0) {
            saldo -= cantidad;
            return true;
        } else
            return false;
    }
    boolean transferirCantidad ( CuentaBancaria cuentaDestino, double cantidad ) {
        if ( cuentaDestino != null && this.retirarCantidad(cantidad) ) {
            cuentaDestino.ingresarCantidad(cantidad);
            return true;
        } else
            return false;
    }

    public static void main ( String[] args )  {
        CuentaBancaria a = new CuentaBancaria( "Julia", 500 );
        CuentaBancaria b = new CuentaBancaria( "Alex", 1000 );

        a.ingresarCantidad(120);
        a.getSaldo();
        System.out.println(a.getSaldo());

        b.retirarCantidad(200);
        b.getSaldo();
        System.out.println(b.getSaldo());

        a.transferirCantidad(b, 120);
        a.getSaldo();
        System.out.println(a.getSaldo());
        b.getSaldo();
        System.out.println(b.getSaldo());
    }
}
