/**
 * Esta clase representa un rectangulo mediante sus dimensiones base y altura. 
 * Dispone d etres constructores, uno para crear uno 1x1, otro que crea un cuadrado con un solo parametro, y otro quew establece la base y altura. 
 * Tiene metodos para calcular el area y perimetro, consultar dimensiones, modificar dimensiones, y comprobar si el rectangulo e sun cuadrado.
 * 
 * Fecha: 20261129
 * @author: julia Amoros
 */

public class Rectangulo {
    double base;
    double altura;

    Rectangulo () {
        this( 1, 1 );
    }
    Rectangulo ( double lado ) {
        this( lado, lado );
    }
    Rectangulo ( double base, double altura ) {
        this.base = base;
        this.altura = altura;
    }

    double calcularArea () {
        return base * altura;
    }
    double calcularPerimetro () {
        return 2 * ( base + altura );
    }

    double getBase () {
        return base;
    }
    double getAltura () {
        return altura;
    }

    void setBase ( double base ) {
        this.base = base;
    }
    void setAltura ( double altura ) {
        this.altura = altura;
    }

    boolean esCuadrado () {
        return base == altura;
    }
}