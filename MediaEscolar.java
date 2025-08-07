import java.util.Scanner;

public class MediaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Arrays para armazenar as notas
        double[] notas = new double[8];

        // Recebe as 8 notas do aluno
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Nota %d: ", i + 1);
            notas[i] = scanner.nextDouble();
        }

        // Calculando as médias bimestrais (2 notas por bimestre)
        double mediaBimestre1 = (notas[0] + notas[1]) / 2;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2;

        // Calculando as médias semestrais (2 bimestres por semestre)
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;

        // Calculando a média final (média dos dois semestres)
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibindo os resultados
        System.out.println("\nResultados:");
        System.out.printf("Média do 1º Bimestre: %.2f\n", mediaBimestre1);
        System.out.printf("Média do 2º Bimestre: %.2f\n", mediaBimestre2);
        System.out.printf("Média do 3º Bimestre: %.2f\n", mediaBimestre3);
        System.out.printf("Média do 4º Bimestre: %.2f\n", mediaBimestre4);
        System.out.printf("Média do 1º Semestre: %.2f\n", mediaSemestre1);
        System.out.printf("Média do 2º Semestre: %.2f\n", mediaSemestre2);
        System.out.printf("Média Final: %.2f\n", mediaFinal);

        // Fechar o scanner
        scanner.close();
    }
}
