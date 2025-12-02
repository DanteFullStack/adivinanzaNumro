import java.util.Random;
import java.util.Scanner;

public class main {

    //Crea un programa que simule un juego de adivinanzas.
    //   El programa debe generar un número aleatorio entre 0 y 100

    public static void main(String[] args) {
        //Se crea el objeto tipo random
        Random random = new Random();

        //entrada de datos
        Scanner teclado = new Scanner(System.in);
        System.out.println("*********************************************");
        System.out.println("Bienvenidos a juego de las Adivinanzas");
        System.out.println("*****Proyecto de Alura Latam******" );
        System.out.println("Adivina el numero");
        System.out.println("Tienes 5 oportunidades");

        //Variable para el ciclo while
        int  contador = 0;

        //Variable para intentos(5)
        int intentos = 5;

        //Variable para sortear numero
        int inicial = random.nextInt(100);

        //condicion para adivinar el numero
        while (contador <= intentos ) {
            System.out.println("INGRESA UN NUMERO");
            int numero = teclado.nextInt();

            if (numero == inicial){
                System.out.println("Eres un crack, numerp correcto");
                break;
            } else if (numero < inicial) {
                System.out.println("El numero es mayor");
            }else {
                System.out.println("El numero es menor");
            }
            contador ++;
            System.out.println("Te quedan " + (intentos - contador) + " intentos");
        }
        if (contador == intentos){
            System.out.println("Limite de intentos agotados");
        }else {
            System.out.println("El numero corrercto es: " + inicial);
        }
    }
}
