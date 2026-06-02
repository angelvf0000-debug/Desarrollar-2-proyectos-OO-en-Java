package caracteresfrasepoo;

import javax.swing.JOptionPane;

public class CaracteresFrasePOO {

    public static void main(String[] args) {
        // TODO code application logic here
        String frase;
        frase = JOptionPane.showInputDialog("Introduce una frase");
        // Crea el objeto objCarl
        Caracter objCar1 = new Caracter();
        objCar1.setFrase(frase);
        objCar1.calcularVocalesConsonantesDigitosEspeciales();
        System.out.println("Total de vocales: " + objCar1.getTotVocales());
        System.out.println("Total de consonantes: " + objCar1.getTotConsonantes());
        System.out.println("Total de Digitos: " + objCar1.getTotConsonantes());
        System.out.println("Total de Caracteres especiales: " + objCar1.getTotCaracteresEspeciales());


        frase = "Tecnologico del valle de Oaxaca";
        // Creo el objeto objCar2
        Caracter objCar2 = new Caracter(frase, 0, 0, 0, 0);
        objCar2.calcularVocalesConsonantesDigitosEspeciales();
        System.out.println("Total de vocales" + objCar2.getTotVocales());
        System.out.println("Total de consonantes:" + objCar2.getTotConsonantes());
        System.out.println("Total de Digitos" + objCar2.getTotConsonantes());
        System.out.println("Total de Caracteres especiales" + objCar2.getTotCaracteresEspeciales());

    }

}
