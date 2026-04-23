public class VeiculoDeLuxo extends CadastroVeiculos{
    private boolean esportivo;
    private boolean motorista;
    private int qtdLugares;

    public boolean isEsportivo(){
        return esportivo;
    }
    public void setEsportivo(boolean sim){
        esportivo = sim;
    }

    public boolean isMotorista(){
        return motorista;
    }
    public void setMotorista(boolean nao){
        motorista = nao;
    }
    public int getQtdLugares(){
        return qtdLugares;
    }
    public void setQtdLugares(int pqtdlugares){
        qtdLugares = pqtdlugares;
    }


}
