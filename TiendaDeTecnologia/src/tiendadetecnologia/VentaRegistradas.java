package tiendadetecnologia;

public class VentaRegistradas {
    private String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado"};
    private double[] ventas;
    private int cantidadRegistrada;

    public VentaRegistradas() {
        this.ventas = new double[6];
        this.cantidadRegistrada = 0;
    }

    public boolean registrarVenta(double montoVenta) {
        if (montoVenta < 0) {
            return false;
        }
        if (this.cantidadRegistrada >= this.ventas.length) {
            return false;
        }

        this.ventas[this.cantidadRegistrada] = montoVenta;
        this.cantidadRegistrada++;
        return true;
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < this.cantidadRegistrada; i++) {
            total += this.ventas[i];
        }
        return total;
    }

    public double calcularPromedio() {
        if (this.cantidadRegistrada == 0) {
            return 0;
        }
        return this.calcularTotal() / this.cantidadRegistrada;
    }

    public int obtenerIndiceVentaMayor() {
        if (this.cantidadRegistrada == 0) return -1;
        
        int indiceMayor = 0;
        for (int i = 1; i < this.cantidadRegistrada; i++) {
            if (this.ventas[i] > this.ventas[indiceMayor]) {
                indiceMayor = i;
            }
        }
        return indiceMayor;
    }

    public int obtenerIndiceVentaMenor() {
        if (this.cantidadRegistrada == 0) return -1;

        int indiceMenor = 0;
        for (int i = 1; i < this.cantidadRegistrada; i++) {
            if (this.ventas[i] < this.ventas[indiceMenor]) {
                indiceMenor = i;
            }
        }
        return indiceMenor;
    }

    // Métodos auxiliares para que el Main pueda consultar la información sin romper la encapsulación
    public String getNombreDia(int indice) {
        return this.dias[indice];
    }

    public double getVentaDia(int indice) {
        return this.ventas[indice];
    }

    public int getCantidadRegistrada() {
        return this.cantidadRegistrada;
    }
}
