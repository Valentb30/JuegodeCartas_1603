import java.util.Random;

import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int DISTANCIA_CARTAS = 40;

    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < cartas.length; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        pnl.setLayout(null);
        int posicion = MARGEN_IZQUIERDA + DISTANCIA_CARTAS * (TOTAL_CARTAS - 1);
        for (Carta carta : cartas) {
            carta.mostrar(posicion, MARGEN_SUPERIOR, pnl);
            posicion -= DISTANCIA_CARTAS;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        String grupos = "";
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                grupos += Grupo.values()[contadores[i]].name() + " de " + NombreCarta.values()[i].name() + "\n";
            }
        }
        return grupos;
    }

    public String getEscaleras() {
        String mensajeEscaleras = "";
        Pinta[] pintas = Pinta.values();
        NombreCarta[] nombres = NombreCarta.values();

        for (int p = 0; p < pintas.length; p++) {
            int[] valores = new int[nombres.length];
            for (int i = 0; i < cartas.length; i++) {
                if (cartas[i].getPinta() == pintas[p]) {
                    valores[cartas[i].getNombre().ordinal()] = 1;
                }
            }
            int consecutivas = 0;
            String cartasEnEscalera = "";

            for (int i = 0; i < valores.length; i++) {
                if (valores[i] == 1) {
                    consecutivas = consecutivas + 1;
                    if (consecutivas == 1) {
                        cartasEnEscalera = nombres[i].name();
                    } else {
                        cartasEnEscalera = cartasEnEscalera + ", " + nombres[i].name();
                    }
                } else {
                    if (consecutivas >= 2) {
                        mensajeEscaleras = mensajeEscaleras + "Escalera de " + pintas[p].name() + ": "
                                + cartasEnEscalera + "\n";
                    }
                    consecutivas = 0;
                    cartasEnEscalera = "";
                }
            }
            if (consecutivas >= 2) {
                mensajeEscaleras = mensajeEscaleras + "Escalera de " + pintas[p].name() + ": " + cartasEnEscalera
                        + "\n";
            }
        }

        return mensajeEscaleras;
    }

    public int getPuntaje() {
        int n = cartas.length;
        boolean[] marcada = new boolean[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && cartas[i].getNombre() == cartas[j].getNombre()) {
                    marcada[i] = true;
                    marcada[j] = true;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && cartas[i].getPinta() == cartas[j].getPinta()) {
                    int posI = cartas[i].getNombre().ordinal();
                    int posJ = cartas[j].getNombre().ordinal();
                    if (Math.abs(posI - posJ) == 1) {
                        marcada[i] = true;
                        marcada[j] = true;
                    }
                }
            }
        }
        int puntaje = 0;
        for (int i = 0; i < n; i++) {
            if (marcada[i] == false) {
                NombreCarta nombre = cartas[i].getNombre();
                int posicion = nombre.ordinal();

                if (nombre == NombreCarta.AS || nombre == NombreCarta.JACK ||
                        nombre == NombreCarta.QUEEN || nombre == NombreCarta.KING) {

                    puntaje = puntaje + 10;
                } else {
                    puntaje = puntaje + (posicion + 1);
                }
            }
        }

        return puntaje;
    }
}
