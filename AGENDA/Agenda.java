import java.util.ArrayList;

class Agenda {
    private ArrayList<Contato> listContato = new ArrayList<>();

    public void addContato(Contato c){
    listContato.add(c);
    }

    public void listarContatos(){
        for (Contato c : listContato){
        System.out.println(c.getNome() +" - "+ c.getEmail() );
    }
    }

    
}
