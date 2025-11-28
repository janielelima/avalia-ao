import java.util.Scanner;

public class atividade1 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        // Entrada das 8 notas
        System.out.print("Digite notado 1° mensal:");
        double nota1 = scanner.nextDouble();
        System.out.print("Digite notado 2° mensal:");
        double nota2 = scanner.nextDouble();
        System.out.print("Digite notado 3° mensal:");
        double nota3 = scanner.nextDouble();
        System.out.print("Digite notado 4° mensal:");
        double nota4 = scanner.nextDouble();
        System.out.print("Digite notado 5° mensal:");
        double nota5 = scanner.nextDouble();
        System.out.print("Digite notado 6° mensal:");
        double nota6 = scanner.nextDouble();
        System.out.print("Digite notado 7° mensal:");
        double nota7 = scanner.nextDouble();
        System.out.print("Digite notado 8° mensal:");
        double nota8 = scanner.nextDouble();
        // calculos das medias bimestrais do 1° semestre
        double bimestre1 = (nota1+nota2)/2;
        double bimestre2 = (nota3+nota4)/2;
        double semestre1 = (bimestre1 + bimestre2)/2;
// calculos das medias bimestrais do 2° semestre
        double bimestre3 = (nota5+nota6)/2;
        double bimestre4 = (nota7+nota8)/2;
        double semestre2 = (bimestre3 + bimestre4)/2;
        double mediaFinal=(semestre1+semestre2)/2;
        // Saida dos resultados
        System.out.println("nRESULTADO FINAL");
        System.out.println("----------------------");
        System.out.printf("1°Bimestre:%.1f\n",bimestre1);
        System.out.printf("2°Bimestre:%.1f\n",bimestre2);
        System.out.printf("1°Bimestre:%.1f\n",bimestre1);
        System.out.println("----------------------");
        System.out.printf("3°Bimestre:%.1f\n",bimestre3);
        System.out.printf("4°Bimestre:%.1f\n",bimestre4);
        System.out.printf("2°Bimestre:%.1f\n",bimestre2);
        System.out.println("----------------------");

        System.out.printf("Media Final:%.1f\n",mediaFinal);

    }
}

