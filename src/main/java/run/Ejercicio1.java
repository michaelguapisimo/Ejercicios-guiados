package run;

public class Ejercicio1 {
    public static void main(String[] args) {
        //Crear un objeto de la clase Persona
        Persona persona  = new Persona();

        //Asignar valores a los atributos
        persona.nombre = "Michael Ramirez";
        persona.edad = 20;

        //Mostrar los datos de la persona
        System.out.println(persona.mostrarDatos());
    }
}
