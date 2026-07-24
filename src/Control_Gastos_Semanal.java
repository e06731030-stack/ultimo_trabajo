import java.util.Scanner;

public class Control_Gastos_Semanal {
    public static void main(String[] args) {
        Scanner entradaDatos = new Scanner(System.in);
        int opcion;
        double ingreso = 0;
        double gasto = 0;

        do {
            System.out.println(" menu principal ");
            System.out.println("1. Registrar ingreso");
            System.out.println("2. Registrar gasto");
            System.out.println("3. Mostrar resumen");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entradaDatos.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese el monto del ingreso: S/ ");
                    ingreso += entradaDatos.nextDouble();
                    System.out.println("Ingreso registrado correctamente.");
                    break;

                case 2:
                    System.out.print("Ingrese el monto del gasto: S/ ");
                    gasto += entradaDatos.nextDouble();
                    System.out.println("Gasto registrado correctamente.");
                    break;

                case 3:
                    System.out.println(" resumen ");
                    System.out.println("Total de ingresos: S/ " + ingreso);
                    System.out.println("Total de gastos: S/ " + gasto);
                    System.out.println("Saldo disponible: S/ " + (ingreso - gasto));
                    break;

                case 4:
                    System.out.println(" programa finalizado ");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 4);

        entradaDatos.close();
    }
}
