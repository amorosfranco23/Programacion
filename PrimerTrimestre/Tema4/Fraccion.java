/**
 * Esta clase representa una fraccion mediante su numerador y su denominador.
 * Se puede crear una fraccion indicando sus valores y comprobando que el denomiunador no sea 0. Se puede consultar el numerador y denominador, sismplificar laa fraccion, obtener la fraccion i nversa, sumar dos fracciones y multiplicar dos fracciones.
 * Las operaciones crean fracciones nuevas, no modifican las originales.
 * 
 * Fecha: 20261129
 * @author: Julia Amoros
 */

public class Fraccion {
    int numerador;
    int denominador;

    Fraccion ( int numerador, int denominador ) {
        if ( denominador == 0 ) {
            System.out.println("El denominador no puede sesr igual a cero.");
            return;
        }

        this.numerador = numerador;
        this.denominador = denominador;
    }

    int getNumerador () {
        return numerador;
    }
    int getDenominador () {
        return denominador;
    }

    int calcularMCD ( int a, int b ) {
        while ( b != 0 ) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    void simplificar () {
        int mcd = calcularMCD(Math.abs(numerador), Math.abs(denominador));
        numerador /= mcd;
        denominador /= mcd;
    }
    Fraccion inversa () {
        return new Fraccion ( this.denominador, this.numerador );
    }
    Fraccion sumar ( Fraccion otra) {
        int nuevoNum = ( this.numerador * otra.denominador ) + ( otra.numerador * this.denominador );
        int nuevoDen = ( this.denominador * otra.denominador );

        Fraccion resultado = new Fraccion ( nuevoNum, nuevoDen );
        resultado.simplificar();
        return resultado;
    }
    Fraccion multiplicar ( Fraccion otra ) {
        int nuevoNum =  this.numerador * otra.numerador;
        int nuevoDen = this.denominador * otra.denominador;
        
        Fraccion resultado = new Fraccion(nuevoNum, nuevoDen);
        resultado.simplificar();
        return resultado;
    }
}
