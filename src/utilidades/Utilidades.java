package utilidades;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Utilidades {

    /**
     * Lee un entero por consola
     *
     * @param mensaje Mensaje que se mostrará al usuario
     * @return Devuelve el int leido
     */
    public static int leeIntConsola(String mensaje) {
        int num = 0;
        boolean incorrecto = true;
        while (incorrecto) {
            try {
                String cadena = leeStringConsola(mensaje);
                num = Integer.parseInt(cadena);
                incorrecto = false;
            } catch (NumberFormatException nfe) {
                System.out.println("El valor no es un entero.");
                nfe.printStackTrace();
            }
        }
        return num;
    }

    /**
     * Lee un double por consola
     *
     * @param mensaje Mensaje que se mostrará al usuario
     * @return Devuelve el couble leido
     */
    public static double leeDoubleConsola(String mensaje) {
        double num = 0;
        boolean incorrecto = true;
        while (incorrecto) {
            try {
                String cadena = leeStringConsola(mensaje);
                num = Double.parseDouble(cadena);
                incorrecto = false;
            } catch (NumberFormatException nfe) {
                System.out.println("El valor no es un double.");
                nfe.printStackTrace();
            }
        }
        return num;
    }

    /**
     * Lee un float por consola
     *
     * @param mensaje Mensaje que se mostrará al usuario
     * @return Devuelve el float leido
     */
    public static float leeFloatConsola(String mensaje) {
        float num = 0;
        boolean incorrecto = true;
        while (incorrecto) {
            try {
                String cadena = leeStringConsola(mensaje);
                num = Float.parseFloat(cadena);
                incorrecto = false;
            } catch (NumberFormatException nfe) {
                System.out.println("El valor no es un float.");
                nfe.printStackTrace();
            }
        }
        return num;
    }

    /**
     * Lee un String por consola
     *
     * @param mensaje Mensaje que se mostrará al usuario
     * @return Devuelve el String leido
     */
    public static String leeStringConsola(String mensaje) {
        String entrada = "";
        try {
            System.out.print(mensaje + " ");
            BufferedReader consola = new BufferedReader(new InputStreamReader(
                    System.in));
            entrada = consola.readLine();
            System.out.println("");
        } catch (IOException ioe) {
            System.out.println("Error al leer del buffer.");
            ioe.printStackTrace();
        }
        return entrada;
    }

}
