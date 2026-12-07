import java.util.Scanner;

public class carMain {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        carro[] carros = new carro[5];

        System.out.print("Ano atual: ");
        int anoAtual = teclado.nextInt();
        teclado.nextLine();

        for (int i = 0; i < 5; i++) {
            System.out.print("Placa do carro " + (i + 1) + ": ");
            String placa = teclado.nextLine();

            System.out.print("Ano de fabricação: ");
            int ano = teclado.nextInt();
            teclado.nextLine();

            carros[i] = new carro(placa, ano);
        } 

        double totalImpostos = 0;
        int isentos = 0;

        for (int i = 0; i < 5; i++) {
            double imposto = carros[i].calcularImposto(anoAtual);
            System.out.println("Carro " + carros[i].getPlaca() + " - Imposto: R$ " + imposto);

            totalImpostos += imposto;

            if (imposto == 0) {
                isentos++;
            }
        }

        System.out.println("Total de impostos: R$ " + totalImpostos);
        System.out.println("Carros isentos: " + isentos);

        teclado.close();
    }
}