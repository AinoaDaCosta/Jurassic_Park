package dinosaurios;

import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import id.ID;

import java.io.Serializable;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Dinosaurios implements Serializable {

    ID id_ = new ID();
    private int id = ID.id;
    private TipoDeMedio medio;
    private TipoDeAlimentación alimentación;
    private int edadActual;
    private int edadAdulto;
    private double salud;
    private int numVisitantesFav;
    private int apetito;
    private int alpha;
    private String name;

    public Dinosaurios(TipoDeMedio medio, TipoDeAlimentación alimentación, int edadActual, int edadAdulto,
            double salud, int numVisitantesFav, int apetito, String name) {
        this.medio = medio;
        this.alimentación = alimentación;
        this.edadActual = edadActual;
        this.edadAdulto = edadAdulto;
        this.salud = salud;
        this.numVisitantesFav = numVisitantesFav;
        this.apetito = apetito;
        this.name = name;
    }

    //PONEMOS GETTERS Y SETTERS PARA PODER COGER Y CAMBIAR LOS VALORES
    public int getId() {
        return id;
    }

    public TipoDeMedio getMedio() {
        return medio;
    }

    public TipoDeAlimentación getAlimentación() {
        return alimentación;
    }

    public int getEdadActual() {
        return edadActual;
    }

    public int getEdadAdulto() {
        return edadAdulto;
    }

    public double getSalud() {
        return salud;
    }

    public int getNumVisitantesFav() {
        return numVisitantesFav;
    }

    public void setEdadActual(int edadActual) {
        this.edadActual = edadActual;
    }

    public void setSalud(double salud) {
        this.salud = salud;
    }

    public int getApetito() {
        return apetito;
    }

    public void setNumVisitantesFav(int numVisitantesFav) {
        this.numVisitantesFav = numVisitantesFav;
    }

    //CON ESTO SACAMOS POR PANTALLA LOS DATOS PARA QUE EL USUARIO SEPA QUE TENGA
    @Override
    public String toString() {
        return this.name
                + ", id=" + id
                + ", medio=" + medio
                + ", alimentación=" + alimentación
                + ", edadActual=" + edadActual
                + ", edadAdulto=" + edadAdulto
                + ", salud=" + salud
                + ", numVisitantesFav=" + numVisitantesFav
                + "\n";
    }
}
