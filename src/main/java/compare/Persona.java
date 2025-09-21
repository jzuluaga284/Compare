package compare;

public class Persona implements Comparable<Persona> {

    public String nombre;
    public int edad;
    Persona(String nombre,int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    public int getEdad() {
        return edad;
    }

    /**
     * El método compareTo es parte de la interfaz Comparable y se
     * utiliza para definir el orden natural de los objetos de una clase.
     * Implementas este método en tu clase cuando quieres que los objetos de
     * esa clase sean comparables entre sí, permitiendo, por ejemplo,
     * ordenarlos en una colección.
     * @param o the object to be compared.
     * @return
     */
    @Override
    public int compareTo(Persona o) {
        return Integer.compare(this.edad, o.edad);
    }
}
