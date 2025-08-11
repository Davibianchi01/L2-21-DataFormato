import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite uma data (dd/mm/aaaa): ");
        String data = en.nextLine();

        String[] partes = data.split("/");

        if (partes.length != 3) {
            System.out.println("Formato inválido.");
            return;
        }

        int dia, mes, ano;

        try {
            dia = Integer.parseInt(partes[0]);
            mes = Integer.parseInt(partes[1]);
            ano = Integer.parseInt(partes[2]);
        } catch (NumberFormatException e) {
            System.out.println("Data inválida: valores não numéricos.");
            return;
        }

        if (ano < 1) {
            System.out.println("Ano inválido.");
            return;
        }

        if (mes < 1 || mes > 12) {
            System.out.println("Mês inválido.");
            return;
        }

        int maxDias;


        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                maxDias = 31;
                break;
            case 4: case 6: case 9: case 11:
                maxDias = 30;
                break;
            case 2:
                if ((ano % 400 == 0) || (ano % 4 == 0 && ano % 100 != 0)) {
                    maxDias = 29;
                } else {
                    maxDias = 28;
                }
                break;
            default:
                System.out.println("Mês inválido.");
                return;
        }

        if (dia < 1 || dia > maxDias) {
            System.out.println("Dia inválido.");
            return;
        }

        System.out.println("Data válida: " + data);
    }
}
