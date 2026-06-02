
package figurasgeometricaspoo;

public class Cuadrado {
    float lado, area;

    public Cuadrado(float lado) {
        this.lado = lado;
    }

    public void calcularArea(){
        this.area= this.lado*lado;
    }
    
    public float getArea() {
        return area;
    }
    
}
