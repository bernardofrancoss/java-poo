import java.util.Scanner;


public class pessoaMain {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        pessoa pessoas;

        System.out.println("Informe seu nome: ");
        String nome = teclado.nextLine();
        System.out.println("Informe sua idade: ");
        int idade  = teclado.nextInt();

        pessoas = new pessoa(nome, idade);

        int resultado = pessoas.calculaIdade(idade);
        int resultado2 = pessoas.calculaMes(idade);

        System.out.print(nome+" Sua idade em meses é: "+resultado2+"\n Sua Idade em 2050 será: "+resultado);

        teclado.close();
        

    }



}
