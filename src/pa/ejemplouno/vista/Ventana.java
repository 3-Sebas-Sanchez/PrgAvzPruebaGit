
package pa.ejemplouno.vista;

import java.util.Scanner;
import pa.ejemplouno.control.ControlPersona;

public class Ventana {
private ControlPersona cp;
    private Scanner teclado;
    
    public Ventana(ControlPersona cp) {
        this.cp = cp;
        teclado = new Scanner(System.in);
    }
    
    public void leerDato (){
        System.out.println("Escriba su nombre: ");
        String nombre1 = teclado.next();
        this.cp.crearPersona(nombre1);
    }
    
    public void mostrarDato(String nombre){
        System.out.println("Nombre: "+nombre);
        
    }
    
}
