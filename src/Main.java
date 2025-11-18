import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nombre = "Tony Stark";
        String tipoCuenta = "Corriente";
        double saldoDisponible = 1599.99;

        System.out.printf("""
                ******************************************
                
                Nombre del cliente: %s
                El tipo de cuenta es: %s
                Su saldo disponible es: $ %f
                
                """, nombre, tipoCuenta, saldoDisponible);

        String menu = """
               
                *** Escriba el número de la opción deseada ***
                1 - Consultar saldo
                2 - Retirar
                3 - Depositar
                9 - Salir
                """;
        int opcion = 0;
        while(opcion != 9){
            System.out.println(menu);
            Scanner entrada = new Scanner(System.in);
            int seleccion = entrada.nextInt();

            switch (seleccion){
                case 1:
                    System.out.printf("Tu saldo dispobible es de $%f", saldoDisponible);
                    break;
                case 2:
                    System.out.println("Digite la cantidad que desea retirar");
                    Scanner retiro = new Scanner(System.in);
                    int montoARetirar = retiro.nextInt();
                    if (montoARetirar > saldoDisponible) {
                        System.out.println("Saldo insuficiente");
                    } else {
                        saldoDisponible -= montoARetirar;
                        System.out.printf("""
                            El saldo disponible actualizado es de %f
                            Gracias por su preferencia.""", saldoDisponible);

                    }
                    break;
                case 3:
                    System.out.println("Digite el monto a depositar");
                    Scanner deposito = new Scanner(System.in);
                    int montoADepositar = deposito.nextInt();
                    saldoDisponible += montoADepositar;
                    System.out.printf("""
                            Su nuevo saldo actualizado es de %f
                            Gracias por su preferencia.""", saldoDisponible);
                    break;
                case 9:
                    opcion = 9;
                default:
                    System.out.println("Opción no valida");
            }
        }

    }
}