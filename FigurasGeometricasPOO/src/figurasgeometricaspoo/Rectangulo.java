
package figurasgeometricaspoo;

public class Rectangulo {
    float base, altura, area;


    public Rectangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }
    public void calcularArea(){
        this.area= this.base*altura;
    }
    
    public float getArea() {
        return area;
    }
}
