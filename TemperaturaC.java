
import java.util.Scanner;
public class TemperaturaC {
    public static void main(String[] args) {
        // Criando o scanner para capturar a entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Solicita ao usuário a temperatura em graus Celsius
        System.out.print("Digite a temperatura em Celsius: ");
        double celsius = scanner.nextDouble();

        // Calcula a conversão para Fahrenheit e Kelvin
        double fahrenheit = (celsius * 9/5) + 32;
        double kelvin = celsius + 273.15;

        // Exibe os resultados
        System.out.println("\nTemperatura original: " + celsius + "°C");
        System.out.printf("Temperatura em Fahrenheit: %.2f°F\n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

        // Fecha o scanner
        scanner.close();
    }
}
