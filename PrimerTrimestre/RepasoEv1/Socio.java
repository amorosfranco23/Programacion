/**
 * Esta clase representa un socio miembro de un club deportivo, identificable por su nombre y edad. Cada vez que se instancie un socio se le asigna un numero de socio.
 * Se puede consultar el nombre, la edad, el numero de socio y su compañero. Si se desea se puede modificar la edad, o añadirle un año por su cumpleaños. Ademas tambien se le añade un compañero,
 * pero no al instanciarlo, y para terminar se puede consultar el numero total de socios.
 * Fecha: 20261129
 * @author: Julia Amoros
 */

public class Socio {
    String nombre;
    int edad;
    final int numeroSocio;
    Socio companero;
    static int totalSocios = 0;

    Socio ( String nombre, int edad ) {
        this.nombre = nombre;
        this.edad = edad;

        if ( edad < 0 )
            this.edad = 0;
        else
            this.edad = edad;
        totalSocios++;
        this.numeroSocio = totalSocios;
        this.companero = null;
    }
    Socio ( String nombre )  {
        this( nombre, 18 );
    }

    String getNombre () {
        return nombre;
    }
    int getEdad () {
        return edad;
    }
    int getNumeroSocio () {
        return numeroSocio;
    }
    Socio getCompanero () {
        return companero;
    }

    int setEdad ( int nuevaEdad ) {
        if ( edad >= 0 )
            edad = nuevaEdad;
    }

    void cumplirAnios () {
        edad++;
    }
    void asignarSocio ( Socio otro ) {
        if ( otro != null && otro.getNumeroSocio() != this.getNumeroSocio() );
            companero = otro;
    }

    static int getTotalSocios () {
        return totalSocios;
    }
}
