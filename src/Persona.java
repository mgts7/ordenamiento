public class Persona implements
        Comparable<Persona> {
    private String nombre;
    private char sexo;
    private int edad;

    public Persona(char sexo, String nombre, int  edad) {
        this.sexo = sexo;
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", sexo=" + sexo +
                ", edad=" + edad +
                '}';
    }

    public int compareTo(Persona persona) {
        if (this.nombre.compareTo(persona.nombre) != 0) {
            return this.nombre.compareTo(persona.nombre);
        }

        if (this.edad != persona.edad) {
            return this.edad;
        }

        if  (this.sexo == persona.sexo) {
            return 0;
        }

        if (this.sexo =='F'){
            return -1;
        }

        return 1;

    }
}