import java.util.Scanner;

public class Agendamain {
    public static void main(String[] args) {
        String nome, email, ruaR, ruaC;

        Scanner teclado = new Scanner(System.in);

        Agenda agenda = new Agenda();

        for (int aux = 0; aux < 2; aux++) {
            System.out.println("Informe seu nome: ");
            nome = teclado.nextLine();

            System.out.println("Informe seu email: ");
            email = teclado.nextLine();

            System.out.println("Informe a rua residencial: ");
            ruaR = teclado.nextLine();
            Endereco res = new Endereco(ruaR, "100", "Funcionários", "Belo Horizonte", "MG", "30140-000");

            System.out.println("Informe a rua comercial: ");
            ruaC = teclado.nextLine();
            Endereco com = new Endereco(ruaC, "500", "Centro", "Belo Horizonte", "MG", "30130-000");

            Contato contato = new Contato(nome, email, res, com);

            for (int i = 0; i < 2; i++) {
                System.out.println("Informe seu numero: ");
                String tel = teclado.nextLine();
                System.out.println("Informe o tipo do seu telefone: ");
                String tipoTel = teclado.nextLine();

                Telefone telefone = new Telefone(tel, tipoTel);

                contato.addTelefone(telefone);
            }
            agenda.addContato(contato);

        }
        agenda.listarContatos();
        teclado.close();
    

    }
    
    

}
