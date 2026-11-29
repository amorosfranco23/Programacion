/**
 * Esta clase representa un punto cartesiano, definido por sus coordenadas X e Y. Puede ser creaado  en el punto de origen 0.0, y  tambien indicando sus coordenadas.
 * Se puede consultar individualmente cada una de las coordenadas, desplazar el punto una determinada distancia horizontal y vertical, calcular la distancia entre el punto actual 
 * y otro punto recibido por parametro, y determinar si el punto se encuantra en el origen de coordenadas. 
 * 
 * Fecha: 20261129 
 * @author: Julia Amoros
 */

public class Punto {
    double coordenadaX;
    double coordenadaY;

    Punto () {
        this( 0, 0 );
    }

    Punto ( double coordenadaX, double coordenadaY ) {
        this.coordenadaX = coordenadaX;
        this.coordenadaY = coordenadaY;
    }

    double getCoordenadaX () {
        return coordenadaX;
    }
    double getCoordenadaY () {
        return coordenadaY;
    }

    void desplazar ( double distanciaX, double distanciaY ) {
        coordenadaX += distanciaX;
        coordenadaY += distanciaY;
    }

    double calcularDistancia ( Punto punto ) {
        double distanciaX = this.coordenadaX - punto.getCoordenadaX();
        double distanciaY = this.coordenadaY - punto.getCoordenadaY();
        return Math.sqrt( Math.pow( distanciaX, 2 ) + Math.pow( distanciaY, 2 ));
    }

    boolean estaOrigen () {
        return coordenadaX == 0  && coordenadaY == 0;
    }
}