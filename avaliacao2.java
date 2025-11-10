import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada da temperatura em Celsius
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = scanner.nextDouble();

        // Verificação de valor físico possível
        if (celsius < -273.15) {
            System.out.println("Erro: A temperatura não pode ser inferior ao zero absoluto (-273.15 °C).");
        } else {
            // Conversão para Fahrenheit e Kelvin
            double fahrenheit = (celsius * 9 / 5) + 32;
            double kelvin = celsius + 273.15;

            // Exibição dos resultados
            System.out.println("\n--- Conversão de Temperatura ---");
            System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
            System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
            System.out.printf("Temperatura em Kelvin: %.2f K\n", kelvin);

            // Mensagens adicionais com base na faixa de temperatura
            if (celsius <= 0) {
                System.out.println("Observação: Temperatura abaixo ou igual ao ponto de congelamento da água.");
            } else if (celsius >= 35 && celsius < 100) {
                System.out.println("Observação: Temperatura elevada. Mantenha-se hidratado!");
            } else if (celsius >= 100) {
                System.out.println("Observação: Temperatura acima do ponto de ebulição da água!");
            }
        }

        scanner.close();
    }
}
