package ito.poo.unidad2;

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
    System.out.println("Después de eliminar Otoño: " +fresa.getIndice() + " periodo(s)");


    fresa.agregaHectareas(5.0);
    System.out.println("Hectáreas después de ampliar: " + fresa.getHectareas());


    fruta uva = new fruta("Uva", 22.0, 410.0, 750.0, 3);
    uva.agregaPeriodo(new cosecha("verano", 6.5));

    System.out.println(uva);
    System.out.println("Ganancia Verano (Uva): $" + uva.getGananciasPeriodo("Verano"));
}
}
