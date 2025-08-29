package ActProc4;
/*Para cada actividad debe utilizar métodos y control de excepciones.
Utilice los formatos de salida establecidos cuando crea conveniente.
Guarde las Actividades en un package ActProc4. Comprima el paquete para de entregar. */

import javax.swing.JOptionPane;

/*----------------------------------------------------------------------------------------------------- */

/*Escriba un Programa en Java que permita determinar qué cantidad de dinero hay en una caja 
registradora, considerando que se tienen monedas de diez, cinco y un peso, y billetes de cien, 
doscientos y quinientos pesos. */

// Input -> Solicitar al usuario la cantidad que posee de cada valor | Monedas 10c / 5c 1$ | Billetes: $100 / $200 / $500
// Declarar variales de tipo entero para los billetes / float para las monedas
// Proceso -> Multiplicar cada ingresor por el valor especifico y sumarlo al total
// Output -> Expresar el resultado del aquero total

public class Actividad_1 {
    public static void main(String[] args) {
        int n = 0, b1 = 1, b100 = 100, b200 = 200, b500 = 500;
        float c5 = 0.05f, c10 = 0.10f, fondo = 0;
        do {
            n = inicio();
            while (n != 0) {
                n = menu();
                switch (n) {
                    case 1:
                        fondo += lectoC(c5);
                        System.out.println(fondo);
                        break;
                    case 2:
                        fondo += lectoC(c10);
                        /* fondo += cantidad * 0.10; */
                        System.out.println(fondo);
                        break;
                    case 3:
                        fondo += lectorP(b1);
                        System.out.println(fondo);
                        break;
                    case 4:
                        fondo += lectorP(b100);
                        System.out.println(fondo);
                        break;
                    case 5:
                        fondo += lectorP(b200);
                        System.out.println(fondo);
                        break;
                    case 6:
                        fondo += lectorP(b500);
                        System.out.println(fondo);
                        break;
                    default:
                        break;
                }
            }
        } while (n != 0);
        System.out.println(fondo);
        fCode(fondo);
    }
    // Inicio
    public static int inicio() {
        int n = 0;
        Boolean eInicio = true;
        while (eInicio) {
            try {
                n = Integer.parseInt(
                        JOptionPane.showInputDialog(null, "\n 1: Iniciar la conversion" + "\n 0: Salir", null, 1));
                eInicio = false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error en el valor ingresado... Reintentar", null, 2);
                eInicio = true;
            }
        }
        return n;
    }
    // N
    public static int menu() {
        Boolean eMenu = true;
        int b1 = 1, b100 = 100, b200 = 200, b500 = 500, n = 0;
        float c5 = 0.05f, c10 = 0.10f;
        while (eMenu) {
            try {
                n = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "\n 1: Ingresar - " + c5 + "c" + "\n 2: Ingresar - " + c10 + "c" + "\n 3: Ingresar - " + b1
                                + "$" +
                                "\n 4: Ingresar - " + b100 + "$" + "\n 5: Ingresar - " + b200 + "$"
                                + "\n 6: Ingresar - " + b500 + "$" + "\n 0: Salir ",
                        null, 1));
                eMenu = false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error en el valor ingresado... Reintentar", null, 2);
                eMenu = true;
            }
        }
        return n;
    }
    // Medodo lector centavos//
    public static float lectoC(float x) {
        Boolean eCantidad = true;
        int cantidad = 0;
        float fondo = 0, qMonto = x;
        while (eCantidad) {
            try {
                cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingresar -" + qMonto));
                eCantidad = false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error en el valor ingresado... Reintentar", null, 2);
                eCantidad = true;
            }
        }
        fondo += cantidad * qMonto;
        return fondo;
    }
    // Medodo lector pesos//
    public static int lectorP(int x) {
        int cantidad = 0, qMonto = x, fondo = 0;
        cantidad = Integer.parseInt(JOptionPane.showInputDialog("Ingresar: " + "$" + qMonto));
        fondo += cantidad * qMonto;
        return fondo;
    }

    // Final
    public static void fCode(float fondo) {
        float total = fondo;
        JOptionPane.showMessageDialog(null, "El arqueo final de caja es de $: " + total, "Arqueo Final", 1);
    }
}