
/*

Una tienda de productos tecnologicos necesita desarrollar un pograma en java que permita registras y analizar las ventas realizadas durante una semana laborar.actualmente
el encargadorejistra las ventas de manera manual y tiene dificultades para identificar los dias con mayores ingresas, calcular el promedio de ventas y detectar los dias 
en que las ventas estubieron por debajo de lo esperado.
el pograma debera recurir los siguuientes elementos
* registrar los elementos de los dias favorables 
* validar que cada venta registrada sea mayor o igual a cero
* mostrar las ventaas registradar indicando el dia correspondiantecalcular el total de las ventas de la semana
* calcular el promedio de ventas
* 6.- identificar el dia con el dia con la venta mas alta y el dia con la venta mas baja
* 7.- contar cuantos dias iguales tuvieron ventas superiores con venta semanas
* 8.- calcular los dias en el cual las ventas fueron inferiores a lo esperado menor a 8000 pesos
* calcular un reporte final con los calculos anteriores

 */
package tiendadetecnologia;

import javax.swing.JOptionPane;

public class TiendaDeTecnologia {

    public static void main(String[] args) {
        VentaRegistradas tienda = new VentaRegistradas();

        for (int i = 0; i < 6; i++) {
            double monto = 0;
            while (true) {
                String entrada = JOptionPane.showInputDialog(
                        null,
                        "Ingrese laventa del dia " + tienda.getNombreDia(i) + ":"
                );
                if (entrada == null) {
                    break;
                }

                monto = Double.parseDouble(entrada);
                if (monto >= 0) {
                    break; // validación
                }
                JOptionPane.showMessageDialog(null,
                        "La venta debe ser mayor o igual a cero. Intente de nuevo.");
            }
            tienda.registrarVenta(monto);
        }

        String resultado = "VENTAS REGISTRADAS DE LA SEMANA\n";
        for (int i = 0; i < 6; i++) {
            resultado += tienda.getNombreDia(i) + ": $"
                    + tienda.getVentaDia(i) + "\n";
        }

        resultado += "\nTotal de ventas: $" + tienda.calcularTotal() + "\n";
        resultado += "Promedio semanal: $" + tienda.calcularPromedio() + "\n";

        int mayor = tienda.obtenerIndiceVentaMayor();
        int menor = tienda.obtenerIndiceVentaMenor();

        resultado += "\nVenta mas alta: " + tienda.getNombreDia(mayor)
                + " ($" + tienda.getVentaDia(mayor) + ")\n";
        resultado += "Venta mas baja: " + tienda.getNombreDia(menor)
                + " ($" + tienda.getVentaDia(menor) + ")\n";

        int contadorSuperiores = 0;
        for (int i = 0; i < 6; i++) {
            if (tienda.getVentaDia(i) > tienda.calcularPromedio()) {
                contadorSuperiores++;
            }
        }

        resultado += "\nDias con ventas superiores al promedio ("
                + contadorSuperiores + " dias):\n";
        for (int i = 0; i < 6; i++) {
            if (tienda.getVentaDia(i) > tienda.calcularPromedio()) {
                resultado += "- " + tienda.getNombreDia(i)
                        + " ($" + tienda.getVentaDia(i) + ")\n";
            }
        }

        int contadorBajos = 0;
        for (int i = 0; i < 6; i++) {
            if (tienda.getVentaDia(i) < 8000) {
                contadorBajos++;
            }
        }

        resultado += "\nDias con ventas menores a 8000 ("
                + contadorBajos + " dias):\n";
        for (int i = 0; i < 6; i++) {
            if (tienda.getVentaDia(i) < 8000) {
                resultado += "- " + tienda.getNombreDia(i)
                        + " ($" + tienda.getVentaDia(i) + ")\n";
            }
        }

        JOptionPane.showMessageDialog(null, resultado, "Reporte final",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
