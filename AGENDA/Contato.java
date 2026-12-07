import java.util.ArrayList;

class Contato {
    private String nome;
    private String email;
    private ArrayList<Telefone> listTel = new ArrayList<>();
    private Endereco enderecoR;
    private Endereco enderecoC;

    public Contato (String nome, String email,Endereco enderecoR, Endereco enderecoC ){
        this.nome = nome;
        this.email = email;
        this.enderecoC = enderecoC;
        this.enderecoR = enderecoR;

    }

    public String getNome(){
        return nome;
    }
    public String getEmail(){
        return email;
    }
    public Endereco getEnderecoR(){
        return enderecoR;
    }
    public Endereco getEnderecoC(){
        return enderecoC;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setEnderecoR(Endereco enderecoR){
        this.enderecoR = enderecoR;
    }
    public void setEnderecoC(Endereco enderecoC){
        this.enderecoC = enderecoC;
    }

    public void addTelefone(Telefone t){
        listTel.add(t);
    }



    
}
