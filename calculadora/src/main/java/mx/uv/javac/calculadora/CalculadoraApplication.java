package mx.uv.javac.calculadora;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class CalculadoraApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(CalculadoraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- CALCULADORA SPRING BOOT ---");

        System.out.print("Número 1: ");
        double a = sc.nextDouble();
        System.out.print("Número 2: ");
        double b = sc.nextDouble();

        System.out.println("1. Sumar | 2. Restar | 3. Multiplicar | 4. Dividir");
        int op = sc.nextInt();

        double res = 0;
        switch (op) {
            case 1: res = a + b; break;
            case 2: res = a - b; break;
            case 3: res = a * b; break;
            case 4: 
                if (b != 0) res = a / b;
                else { System.out.println("Error: No se puede dividir entre cero."); return; }
                break;
            default: System.out.println("Opción inválida."); return;
        }

        System.out.println(">>> RESULTADO: " + res + "\n");
    }
}