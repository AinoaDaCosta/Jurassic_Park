package escenarios;

import id.ID;
import islas.Islas;
import islas.deCria.Sorna;
import java.io.Serializable;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public abstract class Escenarios implements Serializable {

    private int monedas;
    //CON ESTO LO QUE HACEMOS ES CREAR UN NUEVO ID CADA VEZ QUE SE CREA UN OBJETO DE ESTA CLASE (ESTÁ EN TODAS LAS DE CONSTRUCTOR)
    ID id_ = new ID();
    private int id = ID.id;
    private Islas islaCria = new Sorna();
    private Islas islaExhibicion;
    private static final long serialVersionUID = 1L;

    public Escenarios(int monedas, Islas islaExhibicion) {
        this.monedas = monedas;
        this.islaExhibicion = islaExhibicion;
    }

    //PONEMOS GETTERS Y SETTERS PARA PODER COGER Y CAMBIAR LOS VALORES
    public int getMonedas() {
        return monedas;
    }

    public Islas getIslaCria() {
        return islaCria;
    }

    public Islas getIslaExhibicion() {
        return islaExhibicion;
    }
//CON ESTO SACAMOS POR PANTALLA LOS DATOS PARA QUE EL USUARIO SEPA QUE TENGA

    @Override
    public String toString() {
        return "Escenarios{"
                + ", id=" + id
                + ", monedas=" + monedas
                + ", islaCria=" + islaCria
                + ", alimentación=" + islaExhibicion
                + '}' + "\n";
    }

}
