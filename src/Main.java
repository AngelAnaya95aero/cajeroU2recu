import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        int NIP_CORRECTO = 1234;
        int nipIngresado = 0;
        int intentos = 0;
        final int maximoDeIntentos = 3;


        while (nipIngresado != NIP_CORRECTO && intentos < maximoDeIntentos) {
            System.out.print("ingresa nip de 4 digitos:");
            nipIngresado = sc.nextInt();
            intentos++;

            if (nipIngresado != NIP_CORRECTO)  {
                System.out.print("NIP incorrecto, intentos restantes: " + (maximoDeIntentos - intentos));

            }
        }
        if (nipIngresado == NIP_CORRECTO ) {
            System.out.print("Bienvenido(a).");

            int saldo= 1000;
            int opcion= -1;
            int operaciones= 0;

            while (opcion != 4) {
                System.out.print("menú");
                System.out.print("1. consultar saldo");
                System.out.print("2. depositar");
                System.out.print("0 retirar dinero");
                System.out.print("4. para salir");
                System.out.print("Elige una opción");
                opcion = sc.nextInt();

                if (opcion == 1) {
                    System.out.print("tu saldo actual es de: $" + saldo);
                } else if (opcion ==2 ) {
                    System.out.print ("cuanto desea depositar?: ");
                    int deposito = sc.nextInt();
                    if (deposito > 0) {
                      saldo = saldo + deposito;
                      operaciones++;
                      System.out.print(" deposito exitoso. nuevo saldo: $" + saldo);
                    } else {
                        System.out.print("cantidad no valida ");
                    }
                } else if (opcion == 3) {
                    System.out.print("cuanto deseas retirar?:");
                    int retiro = sc.nextInt();
                    if (retiro <= 0) {
                        System.out.print("cantidad no valida");
                    } else if (retiro > saldo) {
                        System.out.print("fondos insuficientes");
                    } else {
                        saldo = saldo - retiro;
                        if (retiro > 500) {
                            saldo = saldo - 10;
                            System.out.print("se cobro una comision de $10 ");
                        }
                        operaciones++;
                        System.out.print("retiro exitoso. nuevo saldo: $" + saldo);

                    }

                }else if (opcion ==4) {
                    System.out.print("gracias por usar el cajero. hasta luego!");
                }else {
                    System.out.print("opcion no valida intente de nuevo");
                }



            }
            System.out.print("saldo final: $" + saldo );
            System.out.print("operaciones realizadas: " + operaciones);


        } else {
            System.out.print("acceso bloqueado.");
            }
        sc.close();
    }
}
