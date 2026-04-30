public class VeiculoPopular extends CadastroVeiculos{
    private boolean dirHidraulica;
    private boolean arCond;

    public boolean isDirHidraulica(){
        return dirHidraulica;
    }

    public void setDirHidraulica(boolean dirHidraulica){
        this.dirHidraulica = dirHidraulica;
    }

    public boolean isArCond() {
        return arCond;
    }
    public void setArCond(boolean arCond){
        this.arCond = arCond;
    }
}
