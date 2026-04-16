package ito.poo;
import java.util.Comparator;
import java.util.Objects;
public class App {
    static Frutas frutas;

        static void run() {
            frutas = new Frutas("fresa", 1000, 2000, 4000, 0);
            System.out.println("Estado inicial: ");
            System.out.println(frutas);

            frutas.cultibos();
            System.out.println("\nDespués de Cultivar: ");
            System.out.println(frutas);
            System.out.println("Cultivos: " + frutas.getCultibos());

            // ── Prueba equals ─────────────────────────────────────────────────
            Frutas fresa2 = new Frutas("FRESA", 500, 1500, 3000, 0);
            System.out.println("\n¿frutas == FRESA? (equals): " + frutas.equals(fresa2)); // true
        }

        public static void main(String[] args) {
            run();
        }
    }