package ito.poo.unidad2;

public class fruta {
    private String nombre;
    private double hectareas;
    private double costoProTonelada;
    private double precioVentaTonelada;
    private cosecha[] periodos;
    private int indice;
    private int limPeriodos;

    public fruta(String nombre, double hectareas, double costoProTonelada,
                 double precioVentaTonelada, int limPeriodos) {
        this.nombre = nombre;
        this.hectareas = hectareas;
        this.costoProTonelada = costoProTonelada;
        this.precioVentaTonelada = precioVentaTonelada;
        this.limPeriodos = limPeriodos;
        this.periodos = new cosecha[limPeriodos];
        this.indice =0;
    }

    public int Indice() {
        return this.indice;
    }

    public void agregaPeriodo(cosecha periodo) {
        if (this.indice < this.limPeriodos) {
            this.periodos[this.indice] = periodo;
            this.indice++;
        }
    }

    public void eliminaUltimoPeriodo() {
        if (this.indice > 0) {
            this.indice--;
            this.periodos[this.indice] = null;
        }
    }

    public void eliminaPeriodo(String nombrePeriodo) {
        for (int i = 0; i < this.indice; i++) {
            if (this.periodos[i].getNombre().equalsIgnoreCase(nombrePeriodo)) {
                // Recorre los elementos hacia la izquierda
                for (int j = i; j < this.indice - 1; j++) {
                    this.periodos[j] = this.periodos[j + 1];
                }
                this.periodos[this.indice - 1] = null;
                this.indice--;
                return;
            }
        }
    }

    public double getCostoTotalPeriodo(String nombrePeriodo) {
        for (int i = 0; i < this.indice; i++) {
            if (this.periodos[i].getNombre().equalsIgnoreCase(nombrePeriodo)) {
                double totalToneladas = this.hectareas * this.periodos[i].getCantidadEstimadaPorHectarea();
                return totalToneladas * this.costoProTonelada;
            }
        }
        return 0;
    }
    public double getGananciasPeriodo(String nombrePeriodo) {
        for (int i = 0; i < this.indice; i++) {
            if (this.periodos[i].getNombre().equalsIgnoreCase(nombrePeriodo)) {
                double totalToneladas = this.hectareas * this.periodos[i].getCantidadEstimadaPorHectarea();
                double ingresos = totalToneladas * this.precioVentaTonelada;
                double costos = totalToneladas * this.costoProTonelada;
                return ingresos - costos;


            }
        }
        return 0;
    }


    public void agregaHectareas(double cantidad) {
        this.hectareas += cantidad;
    }
    public int getIndice() {
        return this.indice;
    }

    public String getNombre() {
        return nombre;
    }

    public double getHectareas() {
        return hectareas;
    }

    public double getCostoProTonelada() {
        return costoProTonelada;
    }

    public void setCostoProduccionPorTonelada(double costoProduccionPorTonelada) {
        this.costoProTonelada = costoProduccionPorTonelada;
    }

    public double getPrecioVentaTonelada() {
        return precioVentaTonelada;
    }

    public void setPrecioVentaTonelada(double precioVentaPorTonelada) {
        this.precioVentaTonelada = precioVentaPorTonelada;
    }

    public cosecha[] getPeriodos() {
        return periodos;
    }

    @Override
    public String toString() {
        return "Fruta{" +
                "nombre='" + nombre + '\'' +
                ", hectareas=" + hectareas +
                ", costoProduccionPorTonelada=" + costoProTonelada +
                ", precioVentaPorTonelada=" + precioVentaTonelada +
                ", Cantidad de periodos=" + indice +
                '}';
    }
}

