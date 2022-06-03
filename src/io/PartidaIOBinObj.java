package IO;

import java.io.*;
import partida.Partida;

public class PartidaIOBinObj {

    //FUNCION PARA CREAR UN NUEVO FICHERO DONDE GUARDAR LA PARTIDA (PROGRESO)
    public static void save(Partida r, File FICHERO) throws FileNotFoundException {
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            fos = new FileOutputStream(FICHERO);
            oos = new ObjectOutputStream(fos);

            //ESCRIBE EL OBJETO EN ObjectOutputStream
            oos.writeObject(r);
        } catch (IOException ioe) {
            //ESTO TE IMPRIME LA RUTA HASTA LLEGAR AL ERROR
            ioe.printStackTrace();
            System.out.println("Ha habido un error");
        } finally {
            if (oos != null) {
                try {
                    oos.close();
                } catch (IOException ioe) {
                    System.out.println("Flujo no cerrado.");

                }
            }
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException ioe) {
                    System.out.println("Flujo no cerrado.");
                }
            }
        }
    }

    //FUNCION PARA LEER UN FICHERO DONDE ESTABA ALMACENADA LA PARTIDA (PROGRESO)
    public static Partida load(File FICHERO) throws FileNotFoundException, ClassNotFoundException {
        FileInputStream fis = null;
        ObjectInputStream ois = null;
        Partida partida = null;
        try {
            fis = new FileInputStream(FICHERO);
            ois = new ObjectInputStream(fis);
            partida = (Partida) ois.readObject();

        } catch (IOException ioe) {
            ioe.printStackTrace();
            System.out.println("Ha habido un error");
        } finally {
            if (ois != null) {
                try {
                    ois.close();
                } catch (IOException ioe) {
                    System.out.println("Flujo no cerrado.");
                }
            }
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException ioe) {
                    System.out.println("Flujo no cerrado.");
                }
            }
        }
        //TE DEVUELVE EL OBJETO PARTIDA Y LUEGO LO LEES (APLICACION)
        return partida;
    }

}
