
package modelo;


public class Fraccion {
    //Atributos
    public int numerador ;
    public int denominador ;
    public String tipoFraccion;
    
    //Metodo

    @Override
    public String toString() {
        return numerador + "/" + denominador + "\n" +  tipoFraccion;
        
    }
    
}
