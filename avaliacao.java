import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Recebendo as 8 notas do aluno
        System.out.println("Digite as 8 notas anuais:");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando médias bimestrais
        double mediaB1 = (notas[0] + notas[1]) / 2;
        double mediaB2 = (notas[2] + notas[3]) / 2;
        double mediaB3 = (notas[4] + notas[5]) / 2;
        double mediaB4 = (notas[6] + notas[7]) / 2;

        // Calculando médias semestrais
        double mediaS1 = (mediaB1 + mediaB2) / 2;
        double mediaS2 = (mediaB3 + mediaB4) / 2;

        // Calculando média final
        double mediaFinal = (mediaS1 + mediaS2) / 2;

        // Exibindo os resultados
        System.out.println("\nResultados:");
        System.out.printf("1º Bimestre: %.2f\n", mediaB1);
        System.out.printf("2º Bimestre: %.2f\n", mediaB2);
        System.out.printf("1º Semestre: %.2f\n", mediaS1);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.2f\n", mediaB3);
        System.out.printf("4º Bimestre: %.2f\n", mediaB4);
        System.out.printf("2º Semestre: %.2f\n", mediaS2);
        System.out.println("----------------------");
        System.out.printf("Média Final: %.2f\n", mediaFinal);

        scanner.close();
    }
}
