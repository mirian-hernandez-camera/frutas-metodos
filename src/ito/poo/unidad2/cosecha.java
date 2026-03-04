package ito.poo.unidad2;

public class cosecha {
    private String nombre;
    private double cantidadEstimadaPorHectarea;

    public cosecha(String nombre, double cantidadEstimadaPorHectarea) {
        this.nombre = nombre;
        this.cantidadEstimadaPorHectarea = cantidadEstimadaPorHectarea;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCantidadEstimadaPorHectarea() {
        return cantidadEstimadaPorHectarea;
    }

    public void setCantidadEstimadaPorHectarea(double cantidadEstimadaPorHectarea) {
        this.cantidadEstimadaPorHectarea = cantidadEstimadaPorHectarea;
    }

    @Override
    public String toString() {
        return "PeriodoCosecha{" +
                "nombre='" + nombre + '\'' +
                ", cantidadEstimadaPorHectarea=" + cantidadEstimadaPorHectarea +
                '}';
    }
}
