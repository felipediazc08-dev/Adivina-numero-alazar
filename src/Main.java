//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner teclado = new Scanner(System.in);
        boolean adivinado=false;
        int intentos=3;
        int numero;
        int Nramdom = random.nextInt(50) + 1;

        System.out.println("¡Adivina el número del 1 al 50! Tienes " + intentos + " intentos.");
        System.out.println(" ");
        for(int n = 1; n <= intentos; n++){
        System.out.println("Intento "+n+" :");
        numero=teclado.nextInt();

        if(intentos == Nramdom){
            System.out.println("Felicidades as hacertado el numero ");
            adivinado=true;
            break;

        } else if (numero<Nramdom) {
            System.out.println("El numero es mayor ");
        }else {
            System.out.println("El numero es menor" );
        }
      }
        System.out.println(" ");
        if (!adivinado){
            System.out.println("Perdiste el numero era: "+Nramdom+" suerte ala proxima");

        }
    }
}