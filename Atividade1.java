import java.util.Scanner;

public class SistemaEscolar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada das notas
        System.out.print("Digite a nota do 1º Bimestre: ");
        double bimestre1 = scanner.nextDouble();
        
        System.out.print("Digite a nota do 2º Bimestre: ");
        double bimestre2 = scanner.nextDouble();
        
        System.out.print("Digite a nota do 3º Bimestre: ");
        double bimestre3 = scanner.nextDouble();
        
        System.out.print("Digite a nota do 4º Bimestre: ");
        double bimestre4 = scanner.nextDouble();
        
        // Cálculo das médias bimestrais
        double mediaBimestre1 = bimestre1;
        double mediaBimestre2 = bimestre2;
        double mediaBimestre3 = bimestre3;
        double mediaBimestre4 = bimestre4;
        
        double mediaSemestre1 = (bimestre1 + bimestre2) / 2;
        double mediaSemestre2 = (bimestre3 + bimestre4) / 2;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibindo os resultados
        System.out.println("\n1º Bimestre: " + bimestre1);
        System.out.println("2º Bimestre: " + bimestre2);
        System.out.println("1º Semestre: " + mediaSemestre1);
        System.out.println("----------------------------");
        System.out.println("3º Bimestre: " + bimestre3);
        System.out.println("4º Bimestre: " + bimestre4);
        System.out.println("2º Semestre: " + mediaSemestre2);
        System.out.println("----------------------------");
        System.out.println("Média Final: " + mediaFinal);
    }
}
