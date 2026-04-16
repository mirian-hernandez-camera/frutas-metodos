package ito.poo.unidad2;
import java.util.Arrays;
public class main { public static void main(String[] args) {

            fruta fresa = new fruta("fresa", 15.0, 320.0, 580.0, 5);
            fresa.agregaPeriodo(new cosecha("primavera", 4.2));
            fresa.agregaPeriodo(new cosecha("otoño", 3.8));

            System.out.println(fresa);

            double costo = fresa.getCostoTotalPeriodo("Primavera");
            System.out.println("Costo total Primavera: $" + costo);

            double ganancia = fresa.getGananciasPeriodo("Primavera");
            System.out.println("Ganancia estimada Primavera: $" + ganancia);

            fresa.eliminaPeriodo("Otoño");
            System.out.println("Después de eliminar Otoño: " + fresa.getIndice() + " periodo(s)");

            fresa.agregaHectareas(5.0);
            System.out.println("Hectáreas después de ampliar: " + fresa.getHectareas());

            fruta uva = new fruta("Uva", 22.0, 410.0, 750.0, 3);
            uva.agregaPeriodo(new cosecha("verano", 6.5));
            System.out.println(uva);
            System.out.println("Ganancia Verano (Uva): $" + uva.getGananciasPeriodo("Verano"));

            // ── Pruebas equals ────────────────────────────────────────────────
            fruta fresa2 = new fruta("FRESA", 10.0, 300.0, 500.0, 2);
            System.out.println("\n¿fresa == FRESA? (equals): " + fresa.equals(fresa2));   // true
            System.out.println("¿fresa == uva?   (equals): " + fresa.equals(uva));        // false

            // ── Prueba Comparable (compareTo) ─────────────────────────────────
            fruta[] arr = { uva, fresa, new fruta("mango", 8.0, 200.0, 400.0, 2) };
            Arrays.sort(arr);   // usa compareTo → orden alfabético
            System.out.println("\nFrutas ordenadas por nombre:");
            for (fruta f : arr) System.out.println("  " + f.getNombre());

            // ── Prueba Comparator (por hectáreas) ─────────────────────────────
            Arrays.sort(arr, fruta.POR_HECTAREAS);
            System.out.println("\nFrutas ordenadas por hectáreas:");
            for (fruta f : arr) System.out.println("  " + f.getNombre() + " -> " + f.getHectareas() + " ha");

            // ── Prueba cosecha Comparator (por cantidad) ──────────────────────
            cosecha[] periodos = {
                    new cosecha("verano", 6.5),
                    new cosecha("primavera", 4.2),
                    new cosecha("otoño", 3.8)
            };
            Arrays.sort(periodos, cosecha.POR_CANTIDAD);
            System.out.println("\nPeriodos ordenados por cantidad/ha:");
            for (cosecha c : periodos) System.out.println("  " + c);
        }
    }