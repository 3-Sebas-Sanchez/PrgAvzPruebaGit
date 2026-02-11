package pa.ejemplouno.control;

import java.util.Scanner;
import pa.ejemplouno.modelo.Persona;
import pa.ejemplouno.vista.Ventana;

public class ControlPersona {

    private Persona persona;
    private Ventana ventana;
    
    public ControlPersona() {
        ventana = new Ventana(this);
        ventana.leerDato();
        ventana.mostrarDato(persona.getNombre());
    }

    public void crearPersona(String nombre) {
        persona = new Persona();
        persona.setNombre(nombre);
    }
    
    
}
