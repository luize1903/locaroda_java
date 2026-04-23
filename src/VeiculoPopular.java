public class VeiculoPopular extends CadastroVeiculos{
    private boolean dirHidraulica;
    private boolean arCond;

    public boolean isDirHidraulica(){
        return dirHidraulica;
    }

    public void setDirHidraulica(boolean sim){
        dirHidraulica = sim;
    }

    public boolean isArCond() {
        return arCond;
    }
    public void setArCond(boolean nao){
        arCond = nao;
    }
}
