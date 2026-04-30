public class VeiculoUtilitario extends CadastroVeiculos{
    private String tipo;
    private int qtdLugares;
    private int capCarga;

    public String getTipo(){
        return tipo;
    }
    public void setTipo(String ptipo){
        tipo = ptipo;
    }
    public int getQtdLugares(){
        return qtdLugares;
    }
    public void setQtdLugares(int qtdlugares){
        this.qtdLugares = qtdlugares;
    }
    public int getCapCarga(){
        return capCarga;
    }
    public void setCapCarga(int capCarga){
        this.capCarga = capCarga;
    }
}
