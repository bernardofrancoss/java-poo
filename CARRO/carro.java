 class carro {
    private String placa;
    private int anoFabric;


public carro (String placa, int anoFabric){
    this.placa = placa;
    this.anoFabric = anoFabric;
}
public  String getPlaca(){
    return placa;
}
public double calcularImposto(int anoAtual){
    int anosUso = anoAtual - this.anoFabric;
    if (anosUso >= 10) {
        return 0.0;
    }
    double imposto = 500.0 - (anosUso * 100.0);
    if (imposto < 100) {
        imposto = 100.0;
    }
    return imposto;

}
}