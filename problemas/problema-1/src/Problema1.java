import java.util.Scanner;

/**
 * Problema 1: Módulo Geométrico-Vectorial.
 * Propósito: Calcular los incrementos en X y Y, validar la pendiente y obtener
 *            la magnitud (distancia euclidiana) del vector formado entre dos puntos P1 y P2.
 * Entradas:  Coordenadas P1 en formato x1,y1 y P2 en formato x2,y2 (valores reales).
 * Salidas:   Coordenadas ingresadas, incremento en X (deltax), incremento en Y (deltay)
 *            y magnitud del vector en unidades (redondeados a 2 decimales).
 */
public class Problema1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int var_cont1 = 1;

        System.out.println();
        System.out.println("****************************************************************");
        System.out.println("*                                                              *");
        System.out.println("*                 MODULO GEOMETRICO-VECTORIAL                  *");
        System.out.println("*                                                              *");
        System.out.println("****************************************************************");

        do {
            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("* INGRESE LAS COORDENADAS DEL P1 EN EL FORMATO (X1,Y1):        *");
            System.out.print("* >> ");
            // Se lee como cadena para separar ambos valores mediante coma
            String P1 = sc.nextLine();
            String[] str1 = P1.split(",");
            double x1 = Double.parseDouble(str1[0].trim());
            double y1 = Double.parseDouble(str1[1].trim());

            System.out.println("* INGRESE LAS COORDENADAS DEL P2 EN EL FORMATO (X2,Y2):        *");
            System.out.print("* >> ");
            String P2 = sc.nextLine();
            String[] str2 = P2.split(",");
            double x2 = Double.parseDouble(str2[0].trim());
            double y2 = Double.parseDouble(str2[1].trim());
            System.out.println("****************************************************************");

            // Cálculo de incrementos en los ejes X y Y
            double deltax = x2 - x1;
            double deltay = y2 - y1;
            double m;

            // Validación de división entre cero para la pendiente
            if (deltax == 0) {
                System.out.println();
                System.out.println("****************************************************************");
                System.out.println("*                            ERROR!                            *");
                System.out.println("* NO SE PUEDE CALCULAR PENDIENTE, DIVISION ENTRE CERO          *");
                System.out.println("****************************************************************");
                m = 0.0;
            } else {
                m = deltay / deltax;
            }

            // Magnitud del vector usando distancia euclidiana
            double distancia = Math.sqrt(Math.pow(deltax, 2) + Math.pow(deltay, 2));

            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("*                          RESULTADOS                          *");
            System.out.println("****************************************************************");
            System.out.println("* COORDENADAS P1:            " + "(" + x1 + " , " + y1 + ")");
            System.out.println("* COORDENADAS P2:            " + "(" + x2 + " , " + y2 + ")");
            System.out.printf("* INCREMENTO EN X:           %.2f%n", deltax);
            System.out.printf("* INCREMENTO EN Y:           %.2f%n", deltay);
            System.out.printf("* MAGNITUD DEL VECTOR:       %.2f UNIDADES%n", distancia);
            System.out.println("****************************************************************");

            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("* DESEA REALIZAR OTRA OPERACION ?                              *");
            System.out.println("* SI : INGRESE 1                                               *");
            System.out.println("* NO : INGRESE 0                                               *");
            System.out.print("* >> ");
            var_cont1 = sc.nextInt();
            sc.nextLine(); // Limpia salto de línea del buffer
            System.out.println("****************************************************************");
        } while (var_cont1 != 0);

        sc.close();
    }
}
