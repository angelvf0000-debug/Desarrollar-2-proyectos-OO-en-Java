package figurasgeometricaspoo;

public class Triangulo {

    float base, altura, area;

    public Triangulo(float base, float altura) {
        this.base = base;
        this.altura = altura;
    }

    public float getArea() {
        return area;
    }

    public void calcularArea() {
        this.area = this.base * this.altura / 2;
    }
}
