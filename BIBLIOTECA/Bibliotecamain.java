import java.util.Scanner;

public class Bibliotecamain {
    public static void main(String[] args) {
        String nome, numero , endereco;
        String titulo, autor;
        String inicio, fim;

        Scanner teclado = new Scanner(System.in);

        System.out.println("Informe seu nome: ");
        nome = teclado.nextLine();
        System.out.println("Informe seu número: ");
        numero = teclado.nextLine();
        System.out.println("Informe seu endereço: ");
        endereco = teclado.nextLine();
        Pessoa pessoa = new Pessoa(nome,  numero,  endereco);

        System.out.print("Informe o Titulo do Livro: ");
        titulo = teclado.nextLine();
        System.out.println("Informe o autor do Livro:");
        autor = teclado.nextLine();
        Livro livro = new Livro(titulo, autor);

        System.out.println("Informe a data inicial do empretimo:");
        inicio = teclado.nextLine();
        System.out.println("Informe a data final do emprestimo:");
        fim = teclado.nextLine();

        Emprestimo emprestimo = new Emprestimo(inicio, fim, pessoa ,livro);
        System.out.println("nome: "+emprestimo);

          

        
teclado.close();
    



    

        


        

         
    }
    
}
