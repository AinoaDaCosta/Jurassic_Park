package id;

import java.io.Serializable;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class ID implements Serializable {

//INICIALIZAMOS EL ID A 0 PARA QUE EMPIECE POR EL 1. CADA VEZ QUE SE LLAMA A ESTA FUNCION SE INCREMENTA EL CONTADOR
    public static int id = 0;
    private static final long serialVersionUID = 1L;

    public ID() {
        id++;
    }

}
