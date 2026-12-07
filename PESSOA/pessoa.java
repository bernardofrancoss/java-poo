class pessoa {
    String nome;
    int idade;

    public pessoa (String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }
    public String getNome(){
        return nome;
    }
    public int calculaMes (int calculoIdade){
        int idade = calculoIdade * 12;

        return (idade);
    }
    public int calculaIdade (int somaIdade){
        int   idade2 = somaIdade + 24;

        return (idade2);
    }
    


}

