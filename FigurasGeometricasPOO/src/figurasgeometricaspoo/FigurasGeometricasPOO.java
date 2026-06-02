
package figurasgeometricaspoo;

import javax.swing.JOptionPane;

public class FigurasGeometricasPOO {
    private static int menu(){
        String opciones = "Areas de figuras geometricas\n"
                + "1. Circulo\n"
                + "2. Triangulo\n"
                + "3. Rectangulo\n"
                + "4. Cuadrado\n"
                + "5. Salir\n"
                + " Elige opcion:";

        String input = JOptionPane.showInputDialog(opciones);
        int opc = Integer.parseInt(input);
        return opc;
    }


    public static void main(String[] args) {
        // TODO code application logic here
        
        float radio, base, altura, lado;
        String input;
        do{
            int opc = menu ();
            switch (opc){
            
                
                case 1:
                    input = JOptionPane.showInputDialog("Introduce el valor del radio");
                    radio = Float.parseFloat(input);
                    Circulo objCirc = new Circulo(radio);
                    objCirc.calcularArea();
                    JOptionPane.showConfirmDialog(null, "El area es:" + objCirc.getArea());
                    break;
                case 2:
                    input = JOptionPane.showInputDialog("Introduce la base del triangulo");
                    base = Float.parseFloat(input);
                    input = JOptionPane.showInputDialog("Introduce la altura del triangulo");
                    altura = Float.parseFloat(input);
                    Triangulo objTri = new Triangulo(base, altura);
                    objTri.calcularArea();
                    JOptionPane.showConfirmDialog(null, "El area es:" + objTri.getArea());
                    break;
                case 3:
                    input = JOptionPane.showInputDialog("Introduce la base del rectangulo");
                    base = Float.parseFloat(input);
                    input = JOptionPane.showInputDialog("Introduce la altura del rectangulo");
                    altura = Float.parseFloat(input);
                    Rectangulo objRec = new Rectangulo(base, altura);
                    objRec.calcularArea();
                    JOptionPane.showConfirmDialog(null, "El area es:" + objRec.getArea());
                    break;    
                case 4:
                    input = JOptionPane.showInputDialog("Introduce el valor de la lado");
                    lado = Float.parseFloat(input);
                    Cuadrado objCua = new Cuadrado(lado);
                    objCua.calcularArea();
                    JOptionPane.showConfirmDialog(null, "El area es:" + objCua.getArea());
                    break;  
               case 5:
                   System.exit(0);
                   defauit:JOptionPane.showMessageDialog(null,"opcion no valida");
                           
            }
        }while(true);
    }
}
