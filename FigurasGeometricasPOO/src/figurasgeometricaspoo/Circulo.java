
package figurasgeometricaspoo;

/**
 *
 * @author lux
 */
public class Circulo {
    float radio, area;

    public Circulo(float radio) {
        this.radio = radio;
    }

    public float getRadio() {
        return radio;
    }

    public float getArea() {
        return area;
    }
    public void calcularArea(){
        this.area = (float) (Math.PI * Math.pow(this.radio, 2));
    }
}
