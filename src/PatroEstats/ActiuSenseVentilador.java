package PatroEstats;

public class ActiuSenseVentilador extends Actiu{
    public ActiuSenseVentilador(long initialTime){
        super(initialTime);
    }
    public IEstatsVentilador sensor(boolean activar){
        if(fiTemps()){
            return Inactiu.getInactiu();
        }
        if(activar){
            return new ActiuAmbVentilador(initTime);
        }
        else{
            return this;
        }
    }
    public IEstatsVentilador botoVentilador(){
        if(fiTemps()){
            return Inactiu.getInactiu();
        }
        return new ActiuSenseVentiladorExtrafort(super.initTime);
    }

    @Override
    public String getTextEstat() {
        return "Sense Ventilador | " + super.getTextTemporizador();
    }
}
