class Telefone {
    private String numero;
    private String tipoTel;

    public Telefone(String numero, String tipoTel){
        this.numero = numero;
        this.tipoTel = tipoTel;
    
    }
    
    public String getNumero(){
        return numero;
    }
    public String getTipotel(){
        return tipoTel;

    }

    public void setNumero(String numero){
        this.numero = numero;
    }
    public void setTipotel(String tipoTel){
        this.tipoTel = tipoTel;

    }
}
