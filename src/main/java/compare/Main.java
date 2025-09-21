package compare;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String [] args){

        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Ana", 30));
        personas.add(new Persona("Juan", 25));
        personas.add(new Persona("Luis", 35));

        Collections.sort(personas);

        for(Persona persona: personas){
            System.out.println(persona.nombre + "-" + persona.edad);
        }
    }
}
