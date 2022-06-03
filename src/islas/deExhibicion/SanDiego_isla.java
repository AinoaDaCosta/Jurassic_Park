package islas.deExhibicion;

import dinosaurios.Dinosaurios;
import enumerados.PoderAdquisitivo;
import instalaciones.Instalaciones;
import islas.Islas;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class SanDiego_isla extends Islas {

    private int visitantesMes = 2000;
    private PoderAdquisitivo nivelAdquisitivo = PoderAdquisitivo.Bajo;
    private int visitantesActual;

    public SanDiego_isla() {
        super(100, 5000, "San Diego");
    }

    //CUENTA CON LAS FUNCIONES DE CALCULARVISITANTES, REPAPARTIRVISITANTES Y CALCULAR GANANCIAS (VALORES DIFERENTES PARA CADA ISLA)
    public void calcularVisitantes() {
        int sumaHectares = 0;
        int sumaSalud = 0;
        int countDino = 0;
        for (Instalaciones instalacion : getInstalaciones()) {
            sumaHectares += instalacion.getHectares();
        }
        for (Instalaciones instalacion : getInstalaciones()) {
            for (Dinosaurios dinosaurio : instalacion.getDinosaurios()) {
                sumaSalud += dinosaurio.getSalud();
                countDino++;
            }
        }
        int mediaSalud = 0;
        if (countDino > 0) {
            mediaSalud = sumaSalud / countDino;
        }
        mediaSalud /= 100;

        int visitantesLlega = ((visitantesMes * sumaHectares) / getHectares()) * mediaSalud;
        visitantesActual += visitantesLlega;

        int visitantesAbandona
                = visitantesActual - ((visitantesActual * sumaHectares) / getHectares()) * mediaSalud;
        visitantesActual -= visitantesAbandona;

        if (visitantesActual < 0) {
            visitantesActual = 0;
        }

    }

    public void repatirVisitantes() {
        if (getInstalaciones().size() == 0) {
            return;
        }
        int visitantesPorInsta = visitantesActual / getInstalaciones().size();
        int resto = visitantesActual % getInstalaciones().size();
        for (Instalaciones instalacion : getInstalaciones()) {
            instalacion.setNumVisitantes(visitantesPorInsta);
        }
    }

    public int getEarnings() {
        int moneda = 0;
        for (Instalaciones instalacion : getInstalaciones()) {
            moneda += instalacion.eligeDino(nivelAdquisitivo);
        }
        return moneda;
    }
}
