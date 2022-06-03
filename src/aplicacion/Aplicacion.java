package aplicacion;

import IO.PartidaIOBinObj;
import escenarios.Escenarios;
import escenarios.Evolution;
import escenarios.JurassicPark;
import escenarios.SanDiego;
import id.ID;
import instalaciones.Instalaciones;
import instalaciones.deCria.CAC4;
import instalaciones.deCria.CTC03;
import instalaciones.deCria.CTH05;
import instalaciones.deCria.CVC02;
import instalaciones.deExhibicion.EAC03;
import instalaciones.deExhibicion.ETC02;
import instalaciones.deExhibicion.ETH02;
import instalaciones.deExhibicion.EVC02;
import islas.deExhibicion.Matanceros;
import islas.deExhibicion.Nublar;
import islas.deExhibicion.SanDiego_isla;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import jugador.Jugador;
import partida.Partida;
import utilidades.Utilidades;

/**
 *
 * @author Ainoa Da Costa <ainoa.dacostacunhacunha@usp.ceu.es>
 */
public class Aplicacion {

    static Partida partida;
    static Jugador jugador;
    static Escenarios escenarios;

    public static void main(String[] args) throws IOException {
        boolean stopWhile = true;
        boolean nuevaPartida = true;
        while (stopWhile) {
            int cont = Utilidades.leeIntConsola("Quieres continua una partida guardada?:\n" +
                    "Si: 1 \n" +
                    "No: 2 -> ");
            if (cont == 1) {
                String alias = Utilidades.leeStringConsola("Elige alias guardado: ");
                try {
                    partida = configureFromData(alias);
                    ID.id = partida.ultimoID + 1;
                    jugador = partida.getJugador();
                } catch (FileNotFoundException |NullPointerException| ClassNotFoundException e) {
                    System.out.println("por favor elige un alias que exista");
                    continue;
                }
                nuevaPartida = false;
                stopWhile = false;
            } else if (cont == 2) {
                stopWhile = false;
            } else {
                System.out.println("Por favor elige una de las opciones dadas");
            }
        }

        if (nuevaPartida){
            String alias = Utilidades.leeStringConsola("Elige un alias: ");

            // PANEL QUE TE DA A ELEGIR EL ESCENARIO DE INICIO
            String opcion = "Elige escenario: \n"
                    + "Jurassic Park : 1 \n"
                    + "Jurassic park, San Diego: 2 \n"
                    + "Jurassic Word, Evolution: 3 ->";

            stopWhile = true;
            int numSwitch = 0;

            // BUCLE PARA ELEGIR EL NUMERO DE ESCENARIO QUE QUIERES
            while (stopWhile) {
                numSwitch = Utilidades.leeIntConsola(opcion);
                if (numSwitch >= 1 && numSwitch <= 3) {
                    stopWhile = false;
                } else {
                    System.out.println("Por favor elige una de las opciones dadas");
                }
            }

            //CONFIGURAR LA PARTIDA -> EL ESCENARIO Y EL ALIAS (FUNCIÓN ABAJO)
            configureEscenario(numSwitch, alias);
            //TODO: guardar alias y ... en un archivo

            //CONFIGURAR LA ISLA DE CRIANZA (FUNCIÓN ABAJO)
            comprarInstalcionCrianza();

            //CONFIGURAR LA ISLA DE EXHIBICIÓN (FUNCIÓN ABAJO)
            comprarInstalacionExhibicion();

            //COMPRAR MAS ALIMENTOS PARA LA ISLA (FUNCIÓN ABAJO)
            comprarAlimentos();

            //MOVER ALIMENTOS A OTRAS ISLAS (FUNCIÓN ABAJO)
            moverAlimentos();
        }


        //PARTE DE SIMULACION
        simulacion();
        System.out.println(jugador);

    }

    public static void moverAlimentos() {
        int cantidadElegida;
        int opcionIsla;
        int err;
        int idInstalacion;
        while (true) {
            //PREGUNTAMOS ID DE LA ISLA PARA SACAR COMIDA
            System.out.println(jugador);
            opcionIsla = Utilidades.leeIntConsola("Elige la isla para sacar comida \n" +
                "Isla Crianza : 1\n" +
                "Isla de exhibicion:  2\n" +
                "No mover:  3 ->"
            );
            //PREGUNTAMOS ID DE LA INSTLACION PARA METER COMIDA
            if (opcionIsla >= 1 && opcionIsla <= 2) {
                idInstalacion = Utilidades.leeIntConsola("Elige id de la instalacion");
                //PREGUNTAMOS LA CANTIDAD QUE QUIERE MOVER
                cantidadElegida = Utilidades.leeIntConsola("Elige la cantidad de alimento que quieres comprar: ");
                if (opcionIsla == 1) {
                    err = jugador.getIslaCria().moverAlimentos(cantidadElegida, idInstalacion);
                } else {
                    err = jugador.getIslaExhi().moverAlimentos(cantidadElegida, idInstalacion);
                }
                switch (err) {
                    case -1:
                        System.out.println("La cantidad supera la maxima");
                        break;
                    case -2:
                        System.out.println("Error en ID de instalacion");
                        break;
                    case -3:
                        System.out.println("La isla no tiene suficiente alimentos");
                        break;
                    default:
                        //EJEMPLO (NO HECHO DE LA LISTA DE ACCIONES) DE COMO SE METERIA EN EL ARRAY PARA VISUALIZAR LAS ACCIONES
                        //partida.addAcciones("Hemos movido" + cantidadElegida +"alimentos de ...");

                        if (opcionIsla == 1) {
                            int oldValue = jugador.getIslaCria().getInstalaciones().get(err).getUnidadAlimentacion();
                            jugador.getIslaCria().getInstalaciones().get(err).setUnidadAlimentacion(oldValue + cantidadElegida);
                            oldValue  =  jugador.getIslaCria().getAlimentos();
                            jugador.getIslaCria().setAlimentos(oldValue -  cantidadElegida);
                        } else {
                            int oldValue = jugador.getIslaExhi().getInstalaciones().get(err).getUnidadAlimentacion();
                            jugador.getIslaExhi().getInstalaciones().get(err).setUnidadAlimentacion(oldValue + cantidadElegida);
                            oldValue  =  jugador.getIslaExhi().getAlimentos();
                            jugador.getIslaExhi().setAlimentos(oldValue -  cantidadElegida);
                        }
                        //RESTAMOS EL COSTO AL DINERO DEL JUGADOR
                        jugador.setMonedas(jugador.getMonedas() - cantidadElegida * 5);
                }
            } else if (opcionIsla == 3) {
                break;
            }
            else {
                System.out.println("La opcion de isla no es correcta");
            }
        }

    }

    //FUNCIÓN COMPRAR ALIMENTOS PARA LA ISLA
    public static void comprarAlimentos() {
        int cantidadElegida;
        int opcionIsla;
        int err;
        while (true) {
            System.out.println(jugador);
            opcionIsla = Utilidades.leeIntConsola("Elige la isla para comprar comida\n" +
                "Isla Crianza : 1 \n" +
                "Isla de exhibicion:  2\n" +
                "No Comprar:  3 -> "
            );
            if (opcionIsla >= 1 && opcionIsla <= 2) {
                cantidadElegida = Utilidades.leeIntConsola("Elige la cantidad de alimento que quieres comprar: ");
                if (opcionIsla == 1) {
                    err = jugador.getIslaCria().comprarAlimentos(cantidadElegida, jugador.getMonedas());
                } else {
                    err = jugador.getIslaExhi().comprarAlimentos(cantidadElegida, jugador.getMonedas());
                }
                switch (err) {
                    case 0:
                        System.out.println("No tienes suficiente dinero para comprar esa cantidad de comida");
                        break;
                    case 1:
                        System.out.println("No tienes suficiente esapcio para almacenar esa cantidad de comida");
                        break;
                    case 2:
                        partida.addAcciones("jhfgui");
                        if (opcionIsla == 1) {
                            jugador.getIslaCria().setAlimentos(jugador.getIslaCria().getAlimentos() + cantidadElegida);
                        } else {
                            jugador.getIslaExhi().setAlimentos(jugador.getIslaExhi().getAlimentos() + cantidadElegida);
                        }
                        jugador.setMonedas(jugador.getMonedas() - cantidadElegida * 5);
                }
            } else if (opcionIsla == 3) {
                break;
            }
            else {
                System.out.println("La opcion de isla no es correcta");
            }
        }
    }

    //FUNCIÓN COMPRAR INSTALACIÓN DE EXHIBICIÓN
    public static void comprarInstalacionExhibicion() {
        int numSwitch;
        boolean stopWhile;
        String opcionInstalacion = "Elige instalación de exhibición: \n"
                + "EAC03  : 1 \n"
                + "ETC02 : 2 \n"
                + "ETH05 : 3 \n"
                + "EVC02 : 4 \n"
                + "Salir (No comprar):  5 ->";
        stopWhile = true;
        while (stopWhile) {
            numSwitch = Utilidades.leeIntConsola(opcionInstalacion);
            Instalaciones instalaciones;
            if (numSwitch >= 1 && numSwitch <= 5) {
                switch (numSwitch) {

                    case 1:
                        instalaciones = new EAC03();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para EAC03");
                        } else {
                            jugador.getIslaExhi().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 2:
                        instalaciones = new ETC02();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para ETC02");
                        } else {
                            jugador.getIslaExhi().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 3:
                        instalaciones = new ETH02();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para ETH02");
                        } else {
                            jugador.getIslaExhi().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 4:
                        instalaciones = new EVC02();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para EVC02");
                        } else {
                            jugador.getIslaExhi().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 5:
                        stopWhile = false;
                        break;
                }
            } else {
                System.out.println("Por favor elige una de las opciones dadas");
            }
        }
    }

    //FUNCIÓN COMPRAR INSTALACIÓN DE CRIANZA (OBLIGATORIA AL MENOS 1)
    public static void comprarInstalcionCrianza() {
        int numSwitch;
        boolean stopWhile;
        String opcionInstalacion = "Elige instalación de cría: \n"
                + "CAC4  : 1 \n"
                + "CTC03 : 2 \n"
                + "CTH05 : 3 \n"
                + "CVC02 : 4 \n"
                + "Salir (No comprar): 5 -> ";

        stopWhile = true;
        while (stopWhile) {
            numSwitch = Utilidades.leeIntConsola(opcionInstalacion);
            Instalaciones instalaciones;
            if (numSwitch >= 1 && numSwitch <= 5) {
                switch (numSwitch) {

                    case 1:
                        instalaciones = new CAC4();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para CAC4");
                        } else {
                            jugador.getIslaCria().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 2:
                        instalaciones = new CTC03();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para CTC03");
                        } else {
                            jugador.getIslaCria().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 3:
                        instalaciones = new CTH05();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para CTH05");
                        } else {
                            jugador.getIslaCria().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 4:
                        instalaciones = new CVC02();
                        if (instalaciones.getCosteConstruccion() > jugador.getMonedas()) {
                            System.out.println("No tienes suficiente monedad para CVC02");
                        } else {
                            jugador.getIslaCria().getInstalaciones().add(instalaciones);
                            jugador.setMonedas(jugador.getMonedas() - instalaciones.getCosteConstruccion());
                        }
                        break;
                    case 5:
                        if (jugador.getIslaCria().getInstalaciones().size() > 0) {
                            stopWhile = false;
                            break;

                        } else {
                            System.out.println("Tienes que comprar al menos una instalación para empezar el juego");
                        }
                }
            } else {
                System.out.println("Por favor elige una de las opciones dadas");
            }
        }
    }

    //FUNCIÓN CONFIGURAR EL ESCENARIO Y EL ALIAS PARA EMPEZAR LA PARTIDA
    public static void configureEscenario(int tipoEscenario, String alias) {
        switch (tipoEscenario) {
            //UNA VEZ SELECCIONADO EL ESCENARIO COGEMOS LAS MONEDAS Y LA ISLA ASIGNADA EN CADA CONSTRUCTOR
            case 1:
                escenarios = new JurassicPark();
                jugador = new Jugador(alias, escenarios.getMonedas(), escenarios.getIslaExhibicion());
                partida = new Partida(jugador, escenarios, 1, true);
                break;

            case 2:
                escenarios = new SanDiego();
                jugador = new Jugador(alias, escenarios.getMonedas(), (SanDiego_isla)escenarios.getIslaExhibicion());
                partida = new Partida(jugador, escenarios, 1, true);
                break;
            case 3:
                escenarios = new Evolution();
                jugador = new Jugador(alias, escenarios.getMonedas(), escenarios.getIslaExhibicion());
                partida = new Partida(jugador, escenarios, 1, true);
                break;
        }
    }

    //FUNCION DE MOVER DINOSAURIO
    public static void moverDino() {
        int numSwitch;
        boolean stopWhile;
        stopWhile = true;
        while (stopWhile) {
            int trasladar = Utilidades.leeIntConsola("Quiere trasladar los dinos?:\n" +
                    "Si: 1 \n" +
                    "No: 2 -> ");
            if (trasladar == 2){
                stopWhile = false;
            } else if (trasladar == 1) {
                int opcionDino = Utilidades.leeIntConsola("Elige id de dinosaurio: ");
                int opcionIdCria = Utilidades.leeIntConsola("Elige id de la instalacion de crianza para sacar los dinos: ");
                int opcionIdExhi = Utilidades.leeIntConsola("Elige id de la instalacion de Exhibicion para meter dinos: ");
                numSwitch = jugador.trasladarDinos(opcionDino, opcionIdCria, opcionIdExhi, jugador.getMonedas());
                Instalaciones instalaciones;
                //AQUI SE IMPRIMEN TODOS LOS CASOS QUE PUEDE DAR DE ERROR CON UN SWITCK
                switch (numSwitch) {
                    case -1:
                        System.out.println("id de instalacion de crianza invalido");
                        break;
                    case -2:
                        System.out.println("id de instalacion de exhibicion invalido");
                        break;
                    case -3:
                        System.out.println("id de Dino invalido");
                        break;
                    case -4:
                        System.out.println("salud de dino elegido es menor que 75");
                        break;
                    case -5:
                        System.out.println("EL dino elegido no es adulto");
                        break;
                    case -6:
                        System.out.println("No hay espacio en la instalacion de exhibicion");
                        break;
                    case -7:
                        System.out.println("No tiene suficiente monedas para trasladar dinos");
                        break;
                    case -8:
                        System.out.println("Medio o Alimentacion invalido");
                        break;
                    default:
                        int oldValue = jugador.getMonedas();
                        jugador.setMonedas(oldValue - numSwitch);
                }
            } else {
                System.out.println("Por favor elige una de las opciones dadas");
            }
        }
    }

    //FUNCION PARA DESCARTAR UN DINOSAURIO
    public static void descartaDino(){
        boolean stopWhile = true;
        while (stopWhile) {
            int descarte = Utilidades.leeIntConsola("Escoja isla para descartar dinosaurio?:\n" +
                    "Isla Crianza: 1 \n" +
                    "ISla de exhibicion: 2 \n" +
                    "No descartar: 3 -> ");
            if (descarte == 3) {
                stopWhile = false;
            } else if (descarte == 1 || descarte == 2) {
                int opcionDino = Utilidades.leeIntConsola("Elige id de dinosaurio: ");
                int opcionIdInstalacion = Utilidades.leeIntConsola("Elige id de la instalacion de" +
                        " crianza para sacar los dinos: ");
                int err;
                if (descarte == 1) {
                    err = jugador.getIslaCria().descartarDino(opcionDino, opcionIdInstalacion, jugador.getMonedas());
                } else {
                    err = jugador.getIslaExhi().descartarDino(opcionDino, opcionIdInstalacion, jugador.getMonedas());
                }
                switch (err) {
                    case -1:
                        System.out.println("moneda insuficiente para descartar dinosaurio");
                        break;
                    case -2:
                        System.out.println("id de instalacion invalido");
                        break;
                    case -3:
                        System.out.println("id de Dino invalido");
                        break;
                    default:
                        jugador.setMonedas(jugador.getMonedas() - err);
                        break;
                }

            } else {
                System.out.println("Por favor elige una de las opciones dadas");
            }
        }
    }

    //FUNCIÓN EMPEZAR LA SIMULACIÓN DEL JUEGO (PARTIDA)
    public static void simulacion() throws IOException {
        while (partida.getStatus()) {
            System.out.println("*********************************Ronda: "
                    + partida.getRonda() +" *************************************");
            //CLONAR Y ALIMENTAR
            jugador.getIslaCria().clonar();
            jugador.getIslaCria().alimentar();

            //REVISION DE LA ISLA DE EXHIBICION
            jugador.getIslaExhi().alimentar();

            //CALCULAR VISITANTES
            if (jugador.getIslaExhi() instanceof SanDiego_isla)
                ((SanDiego_isla)jugador.getIslaExhi()).calcularVisitantes();
            if (jugador.getIslaExhi() instanceof Nublar)
                ((Nublar)jugador.getIslaExhi()).calcularVisitantes();
            if (jugador.getIslaExhi() instanceof Matanceros)
                ((Matanceros)jugador.getIslaExhi()).calcularVisitantes();

            //REPARTIR VISITANTES
            if (jugador.getIslaExhi() instanceof SanDiego_isla)
                ((SanDiego_isla)jugador.getIslaExhi()).repatirVisitantes();
            if (jugador.getIslaExhi() instanceof Nublar)
                ((Nublar)jugador.getIslaExhi()).repatirVisitantes();
            if (jugador.getIslaExhi() instanceof Matanceros)
                ((Matanceros)jugador.getIslaExhi()).repatirVisitantes();

            //ELEGIR DINOSAURIOS
            int monedaGanado = 0;
            if (jugador.getIslaExhi() instanceof SanDiego_isla)
                monedaGanado = ((SanDiego_isla)jugador.getIslaExhi()).getEarnings();
            if (jugador.getIslaExhi() instanceof Nublar)
                monedaGanado = ((Nublar)jugador.getIslaExhi()).getEarnings();
            if (jugador.getIslaExhi() instanceof Matanceros)
                monedaGanado = ((Matanceros)jugador.getIslaExhi()).getEarnings();
            jugador.setMonedas(jugador.getMonedas() + monedaGanado);

            //AUMENTAR EDAD
            jugador.getIslaExhi().aumentaEdad();
            jugador.getIslaCria().aumentaEdad();

            //COMPRAR ALIMENTOS
            comprarAlimentos();

            //MOVER COMIDA
            moverAlimentos();

            //COMPRAR INSTLACION DE CRIANZA
            comprarInstalcionCrianza();

            //COMPRAR INSTLACION DE EXHIBICION
            comprarInstalacionExhibicion();

            //TRANSLADAR DINOSAURIOS
            moverDino();

            //DESCARTAR DINOSAURIOS
            descartaDino();

            partida.setRonda(partida.getRonda() + 1);
            partida.setJugador(jugador);

            boolean stopWhile = true;
            while (stopWhile) {
                int seguir = Utilidades.leeIntConsola("Quiere seguir jugando?:\n" +
                        "Si: 1 \n" +
                        "No: 2 -> ");
                if (seguir == 2) {
                    saveData(jugador.getAlias());
                    partida.setStatus(false);
                    stopWhile = false;
                } else if (seguir == 1) {
                    stopWhile = false;
                } else {
                    System.out.println("Por favor elige una de las opciones dadas");
                }
            }
        }
    }

    //FUNCION PARA SALVAR LOS DATOS (FICHERO)
    public static void saveData(String alias) throws IOException {
        //CREAMOS UN ARCHIVO CON LA RUTA
        File  file = new File("src\\data\\"+alias+".dat");
        //SI NO EXISTE CREAMOS UNO NUEVO
        if ( !file.exists( ) )
        {
            file.createNewFile( );
        }
        partida.ultimoID = ID.id;
        //GUARDAMOS LA PARTIDA CREADA
        PartidaIOBinObj.save(partida, file);

    }
    //FUNCION PARA CARGAR UNA PARTIDA YA EXISTENTE
    public static Partida configureFromData(String alias) throws IOException, ClassNotFoundException {
        File  file = new File("src\\data\\"+alias+".dat");
        //CARGAMOS EL FICHERO GUARDADO ANTERIORMENTE PONIENDO EL ALIAS
        return PartidaIOBinObj.load(file) ;
    }
}
