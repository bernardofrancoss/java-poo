class Pessoa {
    private String nome;
    private String numero;
    private String endereco;

    public Pessoa(String nome, String numero, String endereco) {
        this.nome = nome;
        this.numero = numero;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public String getNumero() {
        return numero;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setNome(String nome) {
        this.nome = nome;

    }

    public void setNumero(String numero) {
        this.numero = numero;

    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;

    }
}
