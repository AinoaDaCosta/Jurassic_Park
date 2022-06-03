package partida;

import escenarios.Escenarios;
import id.ID;
import java.io.Serializable;
import java.util.ArrayList;
import jugador.Jugador;

public class Partida implements Serializable {

    private Jugador jugador;
    private Escenarios escenarioPartida;
    ID id_ = new ID();
    private int id = ID.id;
    private int ronda;
    private boolean status;
    public static final long serialVersionUID = 1L;
    private ArrayList<String> acciones = new ArrayList<>();
    public int ultimoID;

    public Partida(Jugador jugador, Escenarios escenarioPartida, int ronda, boolean status) {
        this.jugador = jugador;
        this.escenarioPartida = escenarioPartida;
        this.ronda = ronda;
        this.status = status;
    }

    public boolean getStatus() {
        return status;
    }

    public ID getId_() {
        return id_;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setRonda(int ronda) {
        this.ronda = ronda;
    }

    public int getRonda() {
        return ronda;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public Jugador getJugador() {
        return jugador;
    }

    @Override
    public String toString() {
        return "Partida{"
                + "jugador=" + jugador
                + ", escenarioPartida=" + escenarioPartida
                + ", id_=" + id_
                + ", id=" + id
                + ", ronda=" + ronda
                + ", status=" + status
                + '}';
    }

    // NO ME DA TIEMPO A ACABAR ESTE ULTIMO PUNTO PERO SERÍA HACER UNA LISTA DE ACCIONES Y LUEGO EN CADA FUNCION DE ACCION QUE
    // SEA EXITOSA AÑADIR UN STRING A ESTE ARRAY DE STRINGS Y DECIR AL USUARIO SI QUIERE VER SUS MOVIMIENTOS (IMPRIMIR ARRAY)
    public void addAcciones(String accion) {
        this.acciones.add(accion);
    }
}
