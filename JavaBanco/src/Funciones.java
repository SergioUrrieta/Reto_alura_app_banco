import java.util.Scanner;

public class Funciones {


// funcion para el mnu
  public static void menu(){
      System.out.println("""
                      selecione una opcion: 
                      1.Consultar Saldo
                      2.Depositar Saldo
                      3.Retirar Saldo
                      4.Salir
                      """);
  }
  //funcion para consultar saldo
  public static void consultarSaldo(long saldo){
      System.out.println("""
              Tu saldo Disponible en BancoCat es: 
              """ + saldo);
  }

  // funcion para Depositar saldo
    public static long depositarSaldo(long saldo){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el monto a depositar");
        long deposito = teclado.nextLong();
        saldo = saldo + deposito;

        System.out.println("Deposito exitoso su saldo ahora es de: "+ saldo);
        return saldo;
    }

    //funcion para retirar dinero
    public static long retirarSaldo(long saldo){
      Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el monto a retirar");
        long retiro = teclado.nextLong();
        saldo = saldo - retiro;

        System.out.println("Retiro exitoso su saldo ahora es: " + saldo);
        return saldo;
    }
}
