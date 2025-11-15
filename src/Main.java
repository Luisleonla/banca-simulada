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

        System.out.println("""
                ******************************************
                
                Escriba el número de la opción deseada:
                1 - Consultar saldo
                2 - Retirar
                3 - Depositar
                9 - Salir
                """);
        Scanner entrada = new Scanner(System.in);
        int seleccion = entrada.nextInt();

        switch (seleccion){
            case 1:
                System.out.printf("Tu saldo dispobible es de $%f", saldoDisponible);
        }
    }
}