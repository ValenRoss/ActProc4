package ActProc4;

import java.util.Random;

import javax.swing.JOptionPane;

/*Diseñar un programa en Java que permita al usuario determinar la docena correspondiente a un número 
obtenido en una jugada de ruleta (del 0 al 36) y contar las veces de ocurrencias.

El algoritmo debe ofrecer un menú con las siguientes opciones:

    Ingrese un Número (manual): El usuario ingresa un número entre 0 y 36 (Validar que los números 
    ingresados estén en ese rango)
    Generar un número Aleatorio: Utilizar la librería correspondiente.
    Estadísticas: Mostrar las ocurrencias en ese momento de acuerdo a la siguiente tabla
        Primera docena: 1 a 12
        Segunda docena: 13 a 24
        Tercera docena: 25 a 36
        Número 0: El número 0 no pertenece a ninguna docena
    Salir: Finaliza la ejecución del programa.

    El programa debe repetir el menú hasta que el usuario decida salir.
    Al finalizar mostrar la estadística final, obtener y mostrar la docena con más ocurrencias.

Requerimientos:

    Validar que el número ingresado esté dentro del rango permitido, opciones 1 y 2 (0 a 36).
    Mostrar mensajes claros y adecuados al usuario para cada una de las opciones.
    Debe Utilizar métodos para cada operatoria.
 */

public class Actividad_2 {
    public static void main(String[] args) {
        int valor = 0, nRandom = 0, vMenu = 0, primerDocena = 0, segundaDocena = 0, tercerDocena = 0;
        do {
            vMenu = inicio();
            System.out.println(vMenu);
            valor = numeroL();
            System.out.println(valor);
            nDcena(valor);
            nRandom = random();
            JOptionPane.showMessageDialog(null, "El numero de la ruleta es: " + nRandom,"| Ruleta |", 2);
        } while (valor != 0 || vMenu != 0);

    }
    //Contador Docenas
    public static int contador(){
        int docena = 0;
        if (docena != 0) {
            if (docena <= 12) {
                JOptionPane.showMessageDialog(null, "El valor pertenece a la 1er docena", "| 1er Docena |", 2);
            }
            if (docena > 12 && docena <= 24) {
                JOptionPane.showMessageDialog(null, "El valor pertenece a la 2da docena", "| 2do Docena |", 2);
            }
            if (docena > 24 && docena <= 36) {
                JOptionPane.showMessageDialog(null, "El valor pertenece a la 3er docena", "| 3er Docena |", 2);
            }
        }

    }

    //Random
    public static int random(){
        int randomInt = (int)(Math.random()*36)+1;
        return randomInt;
    }
    // Docena
    public static void nDcena(int valor) {
        int docena = valor;
        if (docena != 0) {
            if (docena <= 12) {
                JOptionPane.showMessageDialog(null, "El valor pertenece a la 1er docena", "| 1er Docena |", 2);
            }
            if (docena > 12 && docena <= 24) {
                JOptionPane.showMessageDialog(null, "El valor pertenece a la 2da docena", "| 2do Docena |", 2);
            }
            if (docena > 24 && docena <= 36) {
                JOptionPane.showMessageDialog(null, "El valor pertenece a la 3er docena", "| 3er Docena |", 2);
            }
        }
    }

    // Dato Leido
    public static int numeroL() {
        Boolean eNumero = true;
        int valor = 0;
        while (eNumero) {
            try {
                valor = Integer.parseInt(JOptionPane.showInputDialog(null, "\n Ingresa el valor para continuar:" + "\n 0 - para salir",
                        "!! Valor Ruleta !!", 2));
                eNumero = false;

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "!Error!", "Error en el valor ingresado", 1);
                eNumero = true;
            }
        }

        return valor;
    }

    // Inicio
    public static int inicio() {
        int valor = 0;
        Boolean eValor = true;
        while (eValor) {
            try {
                valor = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "\n 1 - Iniciar el programa ruleta" + "\n 0 - Salir", null, 1));
                eValor = false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error en el valor ingresado", "!Error!", 1);
                eValor = true;
            }
        }
        return valor;
    }
}
