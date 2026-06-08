package PatroEstats;

public class ActiuAmbVentiladorExtrafort extends Actiu {

    public ActiuAmbVentiladorExtrafort(long initialTime){
        super(initialTime);
    }
    @Override
    public String getTextEstat() {
        return "Ventilador Extra fort | " +  super.getTextTemporizador();
    }

    @Override
    public IEstatsVentilador sensor(boolean activar) {
        if(fiTemps()){
            return Inactiu.getInactiu();
        }
        if(activar){
            return this;
        }
        else{
            return new ActiuSenseVentiladorExtrafort(super.initTime);
        }
    }

    @Override
    public IEstatsVentilador botoVentilador() {
        return Inactiu.getInactiu();
    }

}
