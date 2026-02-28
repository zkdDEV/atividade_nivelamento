import java.text.DecimalFormat;
import java.util.Scanner;

public class Desafio2 {

    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("0.00");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro número: ");
        double primeiroNumero = scanner.nextDouble();
        System.out.println("Digite o segundo número: ");
        double segundoNumero = scanner.nextDouble();

        System.out.println("############################################");
        System.out.println("############################################");

        System.out.println("Escolha o tipo de operação (use os números)");
        System.out.println("1 - Multiplicação");
        System.out.println("2 - Divisão");
        System.out.println("3 - Adição");
        System.out.println("4 - Subtração");
        int escolha = scanner.nextInt();

        System.out.println("############################################");
        System.out.println("############################################");

        switch (escolha){
            case 1:
                System.out.println(primeiroNumero + " X " + segundoNumero + " = " + df.format(primeiroNumero * segundoNumero));
                break;
            case 2:
                System.out.println(primeiroNumero + " / " + segundoNumero + " = " + df.format(primeiroNumero / segundoNumero));
                break;
            case 3:
                System.out.println(primeiroNumero + " + " + segundoNumero + " = " + df.format(primeiroNumero + segundoNumero));
                break;
            case 4:
                System.out.println(primeiroNumero + " - " + segundoNumero + " = " + df.format(primeiroNumero - segundoNumero));
                break;
            default:
                System.out.println("O valor digitado é inválido! \nPor favor reinicie o programa.");
                System.exit(0);
        }
    }

}
