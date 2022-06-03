package jugador;

import dinosaurios.Dinosaurios;
import islas.Islas;
import islas.deCria.Sorna;

import java.io.Serializable;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Jugador implements Serializable {

    private String alias;
    private int monedas;
    private Sorna islaCria = new Sorna();
    private Islas islaExhi;
    //TODO: clase de dashboard
    private static final long serialVersionUID = 1L;

    public Jugador(String alias, int monedas, Islas islaExhi) {
        this.alias = alias;
        this.monedas = monedas;
        this.islaExhi = islaExhi;
    }

    public String getAlias() {
        return alias;
    }

    public int getMonedas() {
        return monedas;
    }

    public Sorna getIslaCria() {
        return islaCria;
    }

    public Islas getIslaExhi() {
        return islaExhi;
    }

    public void setMonedas(int monedas) {
        this.monedas = monedas;
    }

    @Override
    public String toString() {
        return "alias: " + alias
                + ", monedas : " + monedas + "\n"
                + "islaCria" + islaCria + "\n"
                + "islaExhi" + islaExhi
                + "\n";
    }

    //FUNCION DE TRANSLADAR DINOSAURIOS SEGUN EL ID DADO
    public int trasladarDinos(int idDino, int idCria, int idExhibicion, int monedas) {
        int posCria = -1;
        int posExhi = -1;
        int posDino = -1;
        for (int i = 0; i < islaCria.getInstalaciones().size(); i++) {
            if (islaCria.getInstalaciones().get(i).getId() == idCria) {
                posCria = i;
                break;
            }
        }
        //ID DE LA INSTALACION DE CRIANZA INVALIDO
        if (posCria == -1) {
            return -1;

        }

        for (int i = 0; i < islaExhi.getInstalaciones().size(); i++) {
            if (islaExhi.getInstalaciones().get(i).getId() == idExhibicion) {
                posExhi = i;
                break;
            }
        }

        //ID DE LA INSTALACION DE EXHIBICION INVALIDO
        if (posExhi == -1) {
            return -2;
        }

        for (int i = 0; i < islaCria.getInstalaciones().get(posCria).getDinosaurios().size(); i++) {
            if (islaCria.getInstalaciones().get(posCria).getDinosaurios().get(i).getId() == idDino) {
                posDino = i;
            }
        }

        //ID DEL DINOSAURIO INVALIDO
        if (posDino == -1) {
            return -3;
        }
        Dinosaurios dinosaurio = islaCria.getInstalaciones().get(posCria).getDinosaurios().get(posDino);

        //SALUD INSUFICIENTE PARA EL TRANSLADO
        if (dinosaurio.getSalud() < 75) {
            return -4;
        }

        //EDAD INSUFICIENTE PARA EL TRANSLADO
        if (dinosaurio.getEdadActual() < dinosaurio.getEdadAdulto()) {
            return -5;
        }

        //NO HAY ESPACIO
        if ((islaExhi.getInstalaciones().get(posExhi).getDinosaurios().size() + 1)
                > islaExhi.getInstalaciones().get(posExhi).getNumeroEjemplares()) {
            return -6;
        }

        //EL TRANSLADO CUESTA MAS O MENOS DEPENDIENDO DEL TIPO DE MEDIO
        int costeTraslado = 0;
        switch (dinosaurio.getMedio()) {
            case Terrestre:
                costeTraslado = (int) (100 * Math.pow(3, (dinosaurio.getEdadActual()
                        - dinosaurio.getEdadAdulto())) * 5);
                break;
            case Volador:
                costeTraslado = (int) (100 * Math.pow(3, (dinosaurio.getEdadActual()
                        - dinosaurio.getEdadAdulto())) * 15);
                break;
            case Acuático:
                costeTraslado = (int) (100 * Math.pow(3, (dinosaurio.getEdadActual()
                        - dinosaurio.getEdadAdulto())) * 25);
                break;
        }

        //NO TIENES SUFICIENTES MONEDAS
        if (monedas < costeTraslado) {
            return -7;
        }

        if (dinosaurio.getMedio() != islaExhi.getInstalaciones().get(posExhi).getMedio()
                || dinosaurio.getAlimentación() != islaExhi.getInstalaciones().get(posExhi).getAlimentación()) {
            return -8;
        }

        //SE BORRA DEL ARRAY DE INSTALACIONES DE CRIANZA Y SE AÑADE A LA DE EXHIBICION
        islaCria.getInstalaciones().get(posCria).getDinosaurios().remove(posDino);
        islaExhi.getInstalaciones().get(posExhi).getDinosaurios().add(dinosaurio);
        return costeTraslado;
    }
}
