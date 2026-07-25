package Profesores;

public class Prueba3 {

    public static void main(String[] args) {
        Profesor profesor1 = new ProfesorTitular();

        // profesor1.imprimirAnios(); // ERROR DE COMPILACION si descomentas esto

        ProfesorTitular titular = (ProfesorTitular) profesor1;
        titular.imprimirAnios();
    }
}