import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
          boolean verdad = true;
          long saldo =1000000 ;

        System.out.println(" Bienvenido a BancoCat");

          while(verdad){

             Funciones.menu();
              int opcion = teclado.nextInt();

              switch (opcion){
                  case 1 :
                       Funciones.consultarSaldo(saldo);
                      break;
                  case 2:
                     saldo = Funciones.depositarSaldo(saldo);
                      break;
                  case 3:
                      saldo = Funciones.retirarSaldo(saldo);
                      break;
                  case 4 :
                      System.out.println("Gracias por Preferinos hasta pronto...");
                      verdad = false;
                              break;
                  default:
                      System.out.println("Lo sentimos algo salio mal vuelve a intentarlo");
                      break;
              }

          }
    }
}