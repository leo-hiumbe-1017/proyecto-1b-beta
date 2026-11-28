import java.util.Scanner;

/**
 * Problema 2: Módulo Lógico-Financiero (Evaluador de Impuestos).
 * Propósito: Determinar la tasa impositiva (0%, 8% o 16%), el monto del impuesto
 *            y el importe final de un equipo mediante lógica proposicional (p y q).
 * Entradas:  con1 (1 si el comprador es estudiante acreditado, 0 si no),
 *            con2 (1 si el equipo pertenece al catálogo educativo, 0 si no)
 *            y costo del equipo (número real).
 * Salidas:   Resumen con costo, categoría fiscal, porcentaje de impuesto,
 *            total de impuesto e importe final (a 2 decimales).
 */
public class Problema2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int var_cont2 = 1;

        do {
            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("*                                                              *");
            System.out.println("*                   MODULO FINANCIERO-LOGICO                   *");
            System.out.println("*                                                              *");
            System.out.println("****************************************************************");
            System.out.println("* CONTESTE LAS SIGUIENTES PREGUNTAS                            *");
            System.out.println("****************************************************************");

            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("* 1.- EL COMPRADOR ES ESTUDIANTE ACREDITADO ?                  *");
            System.out.println("* INGRESE 1 SI SU RESPUESTA ES AFIRMATIVA,                     *");
            System.out.println("* EN CASO CONTRARIO INGRESE 0                                  *");
            System.out.print("* >> ");
            int con1 = sc.nextInt();
            System.out.println("****************************************************************");

            // Validación: con1 solo acepta 0 o 1
            if (con1 > 1 || con1 < 0) {
                do {
                    System.out.println();
                    System.out.println("****************************************************************");
                    System.out.println("*                            ERROR!                            *");
                    System.out.println("* INGRESE UN VALOR VALIDO                                      *");
                    System.out.print("* >> ");
                    con1 = sc.nextInt();
                    System.out.println("****************************************************************");
                } while (con1 > 1 || con1 < 0);
            }

            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("* 2.- EL EQUIPO ADQUIRIDO PERTENECE AL CATALOGO EDUCATIVO ?    *");
            System.out.println("* INGRESE 1 SI SU RESPUESTA ES AFIRMATIVA,                     *");
            System.out.println("* EN CASO CONTRARIO INGRESE 0                                  *");
            System.out.print("* >> ");
            int con2 = sc.nextInt();
            System.out.println("****************************************************************");

            // Validación: con2 solo acepta 0 o 1
            if (con2 > 1 || con2 < 0) {
                do {
                    System.out.println();
                    System.out.println("****************************************************************");
                    System.out.println("*                            ERROR!                            *");
                    System.out.println("* INGRESE UN VALOR VALIDO                                      *");
                    System.out.print("* >> ");
                    con2 = sc.nextInt();
                    System.out.println("****************************************************************");
                } while (con2 > 1 || con2 < 0);
            }

            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("* 3.- CUAL ES EL COSTO DEL EQUIPO ?                            *");
            System.out.print("* >> ");
            double costo = sc.nextDouble();
            double impues, precio_final;
            System.out.println("****************************************************************");

            // Caso 1: Exención total (p ^ q) -> 0%
            if (con1 == 1 && con2 == 1) {
                impues = costo * 0.0;
                precio_final = impues + costo;
                System.out.println();
                System.out.println("****************************************************************");
                System.out.println("*                     RESUMEN DE LA COMPRA                     *");
                System.out.println("****************************************************************");
                System.out.print("* COSTO:                     ");
                System.out.printf("%.2f%n", costo);
                System.out.println("* CATEGORIA:                 IMP. REDUCIDO");
                System.out.println("* IMPUESTO:                  0%");
                System.out.print("* TOTAL IMPUESTO:            ");
                System.out.printf("%.2f%n", impues);
                System.out.print("* IMPORTE TOTAL:             ");
                System.out.printf("%.2f%n", precio_final);
                System.out.println("****************************************************************");
            }

            // Caso 2: Impuesto reducido ((p ^ ~q) v (~p ^ q)) -> 8%
            if ((con1 == 1 && con2 == 0) || (con1 == 0 && con2 == 1)) {
                impues = costo * 0.08;
                precio_final = impues + costo;
                System.out.println();
                System.out.println("****************************************************************");
                System.out.println("*                     RESUMEN DE LA COMPRA                     *");
                System.out.println("****************************************************************");
                System.out.print("* COSTO:                     ");
                System.out.printf("%.2f%n", costo);
                System.out.println("* CATEGORIA:                 IMP. REDUCIDO");
                System.out.println("* IMPUESTO:                  8%");
                System.out.print("* TOTAL IMPUESTO:            ");
                System.out.printf("%.2f%n", impues);
                System.out.print("* IMPORTE TOTAL:             ");
                System.out.printf("%.2f%n", precio_final);
                System.out.println("****************************************************************");
            }

            // Caso 3: Impuesto general (~p ^ ~q) -> 16%
            if (con1 == 0 && con2 == 0) {
                impues = costo * 0.16;
                precio_final = impues + costo;
                System.out.println();
                System.out.println("****************************************************************");
                System.out.println("*                     RESUMEN DE LA COMPRA                     *");
                System.out.println("****************************************************************");
                System.out.print("* COSTO:                     ");
                System.out.printf("%.2f%n", costo);
                System.out.println("* CATEGORIA:                 IMP. GENERAL");
                System.out.println("* IMPUESTO:                  16%");
                System.out.print("* TOTAL IMPUESTO:            ");
                System.out.printf("%.2f%n", impues);
                System.out.print("* IMPORTE TOTAL:             ");
                System.out.printf("%.2f%n", precio_final);
                System.out.println("****************************************************************");
            }

            System.out.println();
            System.out.println("****************************************************************");
            System.out.println("* DESEA REALIZAR OTRA OPERACION ?                              *");
            System.out.println("* SI : INGRESE 1                                               *");
            System.out.println("* NO : INGRESE 0                                               *");
            System.out.print("* >> ");
            var_cont2 = sc.nextInt();
            sc.nextLine();
            System.out.println("****************************************************************");
        } while (var_cont2 != 0);

        sc.close();
    }
}
