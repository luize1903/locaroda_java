public class VeiculoDeLuxo extends CadastroVeiculos{
    private boolean esportivo;
    private boolean motorista;
    private int qtdLugares;

    public boolean isEsportivo(){
        return esportivo;
    }
    public void setEsportivo(boolean esportivo){
        this.esportivo = esportivo;
    }

    public boolean isMotorista(){
        return motorista;
    }
    public void setMotorista(boolean motorista){
        this.motorista = motorista;
    }
    public int getQtdLugares(){
        return qtdLugares;
    }
    public void setQtdLugares(int qtdLugares){
        this.qtdLugares = qtdLugares;
    }


}
