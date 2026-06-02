package caracteresfrasepoo;

/**
 *
 * @author Lenovo
 */
public class Caracter {

    private String frase;
    int totVocales;
    int totConsonantes;
    int totDigitos;
    int totCaracteresEspeciales;

    //metodo constructor: incializa las propiedades del objeto
    //siempre es public y debe ser del mismo nombre de la clase
    //nunca regresa un valor
    public Caracter() {
        this.frase = "";
        this.totCaracteresEspeciales = 0;
        this.totConsonantes = 0;
        this.totDigitos = 0;
        this.totVocales = 0;

    }

    public Caracter(String frase, int totVocales, int totConsonantes, int totDigitos, int totCaracteresEspeciales) {
        this.frase = frase;
        this.totVocales = totVocales;
        this.totConsonantes = totConsonantes;
        this.totDigitos = totDigitos;
        this.totCaracteresEspeciales = totCaracteresEspeciales;
    }

    public int getTotVocales() {
        return totVocales;
    }

    public int getTotConsonantes() {
        return totConsonantes;
    }

    public int getTotDigitos() {
        return totDigitos;
    }

    public int getTotCaracteresEspeciales() {
        return totCaracteresEspeciales;
    }

    /**
     * @return the frase
     */
    public String getFrase() {
        return frase;
    }

    /**
     * @param frase the frase to set
     */
    public void setFrase(String frase) {
        this.frase = frase;
    }

    public void calcularVocalesConsonantesDigitosEspeciales() {
        int i;
        char caracter;
        String vocales = "aeiouAEIOU";
        for (i = 0; i < this.frase.length(); i++) {
            caracter = this.frase.charAt(i);
            if (Character.isLetter(caracter)) {
                if (vocales.indexOf(caracter) != -1) {
                    this.totVocales++;
                } else {
                    this.totConsonantes++;
                }
            } else if (Character.isDigit(caracter))
                this.totDigitos++;
            else
                this.totCaracteresEspeciales++;
        }
    }
}
