package islas;

import dinosaurios.Dinosaurios;
import id.ID;
import instalaciones.Instalaciones;
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public abstract class Islas implements Serializable {

    private String nombreIsla;
    private int hectares;
    private int alimentos;
    ID id_ = new ID();
    private int id = ID.id;
    private ArrayList<Instalaciones> instalaciones = new ArrayList<>();
    private static final long serialVersionUID = 1L;

    public Islas(int hectares, int alimentos, String nombreIsla) {
        this.alimentos = alimentos;
        this.hectares = hectares;
        this.nombreIsla = nombreIsla;
    }

    public int getHectares() {
        return hectares;
    }

    public int getAlimentos() {
        return alimentos;
    }

    public ArrayList<Instalaciones> getInstalaciones() {
        return instalaciones;
    }

    @Override

    public String toString() {
        return "Isla : " + nombreIsla
                + ", id= " + id
                + ", hectares= " + hectares
                + ", alimentos= " + alimentos + "\n"
                + "instalaciones:  \n" + getInstalacionString()
                + "\n";
    }

    public String getInstalacionString() {
        StringBuilder returnVal = new StringBuilder();
        for (Instalaciones instalacion : instalaciones) {
            returnVal.append(instalacion.toString());
        }
        return returnVal.toString();
    }

    //FUNCION COMPRAR ALIMENTO (SI TIENES DINERO Y ESPACIO SUFICIENTE)
    public int comprarAlimentos(int cantidad, int monedas) {
        int err;
        if (cantidad * 5 > monedas) {
            err = 0;
            return err;
        }
        if (this.hectares * 3 > (cantidad + this.alimentos)) {
            err = 1;
            return err;
        }
        return 2;
    }

    public void setAlimentos(int alimentos) {
        this.alimentos = alimentos;
    }

    public String getNombreIsla() {
        return nombreIsla;
    }

    //FUNCION MOVER ALIMENTOS (SEGUN EL ID UNICO)
    public int moverAlimentos(int cantidad, int idInstalacion) {
        int index = -1;
        for (int i = 0; i < this.instalaciones.size(); i++) {
            if (this.instalaciones.get(i).getId() == idInstalacion) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            return -2;
        }
        //NO TIENES ESA CANTIDAD DE COMIDA PARA MOVER
        if (cantidad > this.alimentos) {
            return -3;
        }
        //ERROR NO SE PUEDE ALMACENAR TANTA CANTIDAD EN LA INSTALACION
        if ((cantidad + this.instalaciones.get(index).getUnidadAlimentacion()) > this.instalaciones.get(index).getCosteConstruccion()) {
            return -1;
        }

        return index;
    }

    //BUCLE PARA ALIMENTAR A LOS DINOSAURIOS DE LAS INSTALACIONES
    public void alimentar() {
        for (Instalaciones instalacion : instalaciones) {
            instalacion.alimentarDinos();
        }
    }

    //BUCLE PARA AUMENTAR LA EDAD DE LOS DINOSAURIOS DE LAS INSTALACIONES
    public void aumentaEdad() {
        for (Instalaciones instalacion : instalaciones) {
            for (Dinosaurios dinosaurio : instalacion.getDinosaurios()) {
                dinosaurio.setEdadActual(dinosaurio.getEdadActual() + 1);
            }
        }
    }

    //FUNCION PARA DESCARTAR UN DINOSAURIO
    public int descartarDino(int idDino, int idInsta, int moneda) {

        //MONEDAS INSUFICIENTES
        if (moneda < 20000) {
            return -1;
        }
        int index = -1;
        int indexDino = -1;
        for (int i = 0; i < instalaciones.size(); i++) {
            if (instalaciones.get(i).getId() == idInsta) {
                index = i;
            }
        }
        // ID DE INSTALACION INVALIDO
        if (index == -1) {
            return -2;
        }

        //BUCLE PARA MIRAR SI EL DINOSAURIO ESTA EN LA INSTALACION
        for (int i = 0; i < instalaciones.get(index).getDinosaurios().size(); i++) {
            if (instalaciones.get(index).getDinosaurios().get(i).getId() == idDino) {
                indexDino = i;
            }
        }

        if (indexDino == -1) {
            return -3;
        }

        instalaciones.get(index).getDinosaurios().remove(indexDino);
        return 20000;

    }

}
