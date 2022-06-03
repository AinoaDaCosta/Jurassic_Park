package instalaciones;

import dinosaurios.Dinosaurios;
import dinosaurios.carnivoros.Monosaurus;
import dinosaurios.carnivoros.Pteranodon;
import dinosaurios.carnivoros.TyrannosaurusRex;
import dinosaurios.carnivoros.Velociraptor;
import dinosaurios.herbivoros.Brachiosaurus;
import enumerados.PoderAdquisitivo;
import enumerados.TipoDeAlimentación;
import enumerados.TipoDeMedio;
import enumerados.TipoDeRecinto;
import id.ID;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Instalaciones implements Serializable {

    private String nombreInstalacion;
    private int costeConstruccion;
    ID id_ = new ID();
    private int id = ID.id;
    private TipoDeMedio medio;
    private TipoDeAlimentación alimentación;
    private int unidadAlimentacion;
    private int numeroEjemplares;
    private int hectares;
    private TipoDeRecinto tipoRecinto;
    private int alpha;
    private ArrayList<Dinosaurios> dinosaurios = new ArrayList<>();
    private int numVisitantes = 0;
    private static final long serialVersionUID = 1L;

    public Instalaciones(int costeConstruccion, TipoDeMedio medio, TipoDeAlimentación alimentación,
            int unidadAlimentacion, int numeroEjemplares, int hectares, TipoDeRecinto tipoRecinto,
            String nombreInstalacion, int alpha) {
        this.alimentación = alimentación;
        this.costeConstruccion = costeConstruccion;
        this.medio = medio;
        this.hectares = hectares;
        this.numeroEjemplares = numeroEjemplares;
        this.tipoRecinto = tipoRecinto;
        this.unidadAlimentacion = unidadAlimentacion;
        this.nombreInstalacion = nombreInstalacion;
        this.alpha = alpha;
    }

    //PONEMOS GETTERS Y SETTERS PARA PODER COGER Y CAMBIAR LOS VALORES
    public int getCosteConstruccion() {
        return costeConstruccion;
    }

    public TipoDeMedio getMedio() {
        return medio;
    }

    public TipoDeAlimentación getAlimentación() {
        return alimentación;
    }

    public int getUnidadAlimentacion() {
        return unidadAlimentacion;
    }

    public int getNumeroEjemplares() {
        return numeroEjemplares;
    }

    public int getHectares() {
        return hectares;
    }

    public TipoDeRecinto getTipoRecinto() {
        return tipoRecinto;
    }

    public ArrayList<Dinosaurios> getDinosaurios() {
        return dinosaurios;
    }

    public int getId() {
        return id;
    }

    public void setUnidadAlimentacion(int unidadAlimentacion) {
        this.unidadAlimentacion = unidadAlimentacion;
    }

    //CON ESTO SACAMOS POR PANTALLA LOS DATOS PARA QUE EL USUARIO SEPA QUE TENGA
    @Override
    public String toString() {
        return "Instalacion: " + this.nombreInstalacion
                + ", id=" + id
                + ", costeConstruccion: " + costeConstruccion
                + ", medio: " + medio
                + ", alimentación: " + alimentación
                + ", unidadAlimentacion: " + unidadAlimentacion
                + ", numeroEjemplares: " + numeroEjemplares
                + ", hectares: " + hectares
                + ", tipoRecinto: " + tipoRecinto + "\n"
                + "dinosaurios: \n" + getDinoString()
                + "\n";
    }

    //APEND AÑADE LAS COSAS AL ARRAY PRA IMPRIMIRLO Y DEVOLVER DE NUEVO EL STRING
    public String getDinoString() {
        StringBuilder returnVal = new StringBuilder();
        for (Dinosaurios dinosaurio : dinosaurios) {
            returnVal.append(dinosaurio.toString());
        }
        return returnVal.toString();
    }

    public boolean clonar() {

        //PRIMERO COMPROBAMOS QUE HAYA ESPACIO PARA OTRO DINOSAURIO
        if (dinosaurios.size() + 1 > this.numeroEjemplares) {
            return false;
        }
        Dinosaurios dino = null;
        boolean stopWhile = true;
        while (stopWhile) {
            Random random = new Random();
            int randnum = random.nextInt(5);
            //EL SWITCH SIRVE PARA DECIDIR QUE DINOSAURIO CORRESPONDE SEGUN EL TIPO DE ALIMENTACIÓN Y MEDIO
            switch (randnum) {
                case 0:
                    if (medio == TipoDeMedio.Acuático && alimentación == TipoDeAlimentación.Carnívoro) {
                        dino = new Monosaurus();
                        stopWhile = false;
                    }
                    break;
                case 1:
                    if (medio == TipoDeMedio.Volador
                            && alimentación == TipoDeAlimentación.Carnívoro) {
                        dino = new Pteranodon();
                        stopWhile = false;
                    }
                    break;
                case 2:
                    if (medio == TipoDeMedio.Terrestre
                            && alimentación == TipoDeAlimentación.Carnívoro) {
                        dino = new TyrannosaurusRex();
                        stopWhile = false;
                    }
                    break;
                case 3:
                    if (medio == TipoDeMedio.Terrestre
                            && alimentación == TipoDeAlimentación.Carnívoro) {
                        dino = new Velociraptor();
                        stopWhile = false;
                    }
                    break;
                case 4:
                    if (medio == TipoDeMedio.Terrestre
                            && alimentación == TipoDeAlimentación.Herbívoro) {
                        dino = new Brachiosaurus();
                        stopWhile = false;
                    }

            }
        }
        Random random = new Random();
        int randnum = random.nextInt(5);
        //PUESTO QUE SOLO HAY UN 20% DE PROBABILIDADES DE ÉXITO ELEGIMOS 1 NUMERO DE LOS 5 Y SI SALE ESE ES EXITOSO (1/5=20%)
        if (randnum == 3) {
            dinosaurios.add(dino);
            return true;
        }
        return false;
    }

    //ORDENAMOS A LOS DINOSAURIOS POR CANTIDAD DE SALUD QUE TENGAN (DE MAYOR A MENOR) -> SORT
    public void sortDinos() {
        Dinosaurios key;
        int j;
        for (int i = 1; i < dinosaurios.size(); i++) {
            key = dinosaurios.get(i);
            j = i - 1;
            while (j >= 0 && dinosaurios.get(j).getSalud() >= key.getSalud()) {
                dinosaurios.set(j + 1, dinosaurios.get(j));
                j = j - 1;
            }
            dinosaurios.set(j + 1, key);
        }
    }

    //FUNCIÓN PARA ALIMENTAR A LOS DINOSAURIOS
    public void alimentarDinos() {
        sortDinos();
        //FORMA DE ESCRIBIR EL FOR PARA QUE RECORRA TODOS LOS DINOSAURIOS
        for (Dinosaurios dinosaurio : dinosaurios) {
            int cantidad = 0;
            int edadAdulto = dinosaurio.getEdadAdulto();
            int edadActual = dinosaurio.getEdadActual();
            double oldSalud = dinosaurio.getSalud();
            if (edadActual < edadAdulto) {
                cantidad = dinosaurio.getApetito() * edadActual;
            } else if (edadActual < 2 * edadAdulto) {
                cantidad = (int) (dinosaurio.getApetito()
                        * Math.pow(2, edadActual - edadAdulto) * alpha);
            } else if (edadActual >= edadAdulto * 2) {
                cantidad = (int) (dinosaurio.getApetito()
                        * Math.pow(2, 2 * edadAdulto) * alpha);
            }
            if (this.unidadAlimentacion < (cantidad * 0.25)) {
                dinosaurio.setSalud(oldSalud - 30.0);
            } else if (this.unidadAlimentacion < (cantidad * 0.75)) {
                dinosaurio.setSalud(oldSalud - 20.0);
            } else if (this.unidadAlimentacion < cantidad) {
                dinosaurio.setSalud(oldSalud - 10.0);
            } else {
                dinosaurio.setSalud(oldSalud + 5);
                if (dinosaurio.getSalud() > 100) {
                    dinosaurio.setSalud(100);
                }
            }
            this.unidadAlimentacion -= cantidad;
            if (this.unidadAlimentacion < 0) {
                this.unidadAlimentacion = 0;
            }
        }

        //SI LA SALUD DEL DINOSAURIO LLEGA A 0 (MUERTO) LO QUITAMOS DE LA LISTA
        for (int i = dinosaurios.size() - 1; i >= 0; i--) {
            if (dinosaurios.get(i).getSalud() <= 0) {
                dinosaurios.remove(i);
            }
        }//TODO : revisame en caso de error raro
    }

    public int eligeDino(PoderAdquisitivo poderAdquisitivo) {
        int donacion = 0;
        Random random = new Random();
        int randnum = random.nextInt(2);
        if (getDinosaurios().size() == 0) {
            return 0;
        }
        if (randnum == 1) {
            random = new Random();
            randnum = random.nextInt(getDinosaurios().size());
            Dinosaurios dinosaurio = getDinosaurios().get(randnum);
            switch (poderAdquisitivo) {
                case Bajo:
                    donacion = (int) (10 * dinosaurio.getEdadAdulto()
                            * (dinosaurio.getSalud() / 100) * 1);
                    break;
                case Medio:
                    donacion = (int) (10 * dinosaurio.getEdadAdulto()
                            * (dinosaurio.getSalud() / 100) * 15);
                    break;
                case Alto:
                    donacion = (int) (10 * dinosaurio.getEdadAdulto()
                            * (dinosaurio.getSalud() / 100) * 30);
                    break;
            }
            getDinosaurios().get(randnum).setNumVisitantesFav(dinosaurio.getNumVisitantesFav() + 1);
        }
        return donacion;
    }

    public int getNumVisitantes() {
        return numVisitantes;
    }

    public void setNumVisitantes(int numVisitantes) {
        this.numVisitantes = numVisitantes;
    }
}
