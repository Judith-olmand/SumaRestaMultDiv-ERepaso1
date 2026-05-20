import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Escriba un número");
            int num = sc.nextInt();
            System.out.println("Escriba otro número");
            int num2 = sc.nextInt();

            int suma = num + num2;
            System.out.println("El resultado de la suma es: " + suma);

            int resta = num - num2;
            System.out.println("El resultado de la resta es: " + resta);

            int multiplicacion = num * num2;
            System.out.println("El resultado de la multiplicacion es: " + multiplicacion);


            if(num2 == 0){
                System.out.println("No se puede dividir por cero");
            } else {
                double division = (double) num / num2;
                System.out.println("El resultado de la division es: " + division);
            }
        }catch (InputMismatchException e){
            System.out.println("Ha de ser un número entero");
        }


    }
}