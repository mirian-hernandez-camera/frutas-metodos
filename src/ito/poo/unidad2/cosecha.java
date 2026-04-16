package ito.poo.unidad2;
import java.util.Comparator;
import java.util.Objects;

    public class cosecha implements Comparable<cosecha> {
        private String nombre;
        private double cantidadEstimadaPorHectarea;

        public cosecha(String nombre, double cantidadEstimadaPorHectarea) {
            this.nombre = nombre;
            this.cantidadEstimadaPorHectarea = cantidadEstimadaPorHectarea;
        }


        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            cosecha other = (cosecha) o;
            return Objects.equals(nombre.toLowerCase(), other.nombre.toLowerCase());
        }

        @Override
        public int hashCode() {
            return Objects.hash(nombre.toLowerCase());
        }


        @Override
        public int compareTo(cosecha other) {
            return this.nombre.compareToIgnoreCase(other.nombre);
        }


        public static final Comparator<cosecha> POR_CANTIDAD =
                Comparator.comparingDouble(c -> c.cantidadEstimadaPorHectarea);


        public String getNombre()                              { return nombre; }
        public void   setNombre(String nombre)                 { this.nombre = nombre; }
        public double getCantidadEstimadaPorHectarea()         { return cantidadEstimadaPorHectarea; }
        public void   setCantidadEstimadaPorHectarea(double v) { this.cantidadEstimadaPorHectarea = v; }

        @Override
        public String toString() {
            return "PeriodoCosecha{nombre='" + nombre +
                    "', cantidadEstimadaPorHectarea=" + cantidadEstimadaPorHectarea + '}';
        }
    }