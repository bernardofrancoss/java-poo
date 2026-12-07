class Emprestimo {
    private Pessoa pessoa;
    private Livro livro;
    private String dataEmpr;
    private String vencimento;

    public Emprestimo(String dataEmpr, String vencimento, Pessoa pessoa, Livro livro) {
        this.dataEmpr = dataEmpr;
        this.vencimento = vencimento;
        this.livro = livro;
        this.pessoa = pessoa;
    }

    public Livro getLivro() {
        return livro;
    }

    public Pessoa getPessoa(){
        return pessoa;
    }

    public String getVencimento() {
        return vencimento;
    }

    public String getDataemp() {
        return dataEmpr;
    }

    public void setDataemp(String dataEmpr) {
        this.dataEmpr = dataEmpr;
    }

    public void setVencimento(String vencimento) {
        this.vencimento = vencimento;
    }
    public void SetPessoa(Pessoa pessoa){
        this.pessoa = pessoa;
    
    }
    public void SetLivro(Livro livro){
        this.livro = livro;
    
    }
        @Override
    public String toString() {
        return "=== Empréstimo ===" +
               "\nNome: " + pessoa.getNome() +
               "\nNúmero: " + pessoa.getNumero() +
               "\nEndereço: " + pessoa.getEndereco() +
               "\nLivro: " + livro.getTitulo() +
               "\nAutor: " + livro.getAutor() +
               "\nData do empréstimo: " + dataEmpr +
               "\nVencimento: " + vencimento;
    }
   
    

}
