package PatroEstats;

public class ActiuSenseVentiladorExtrafort extends Actiu {

    public ActiuSenseVentiladorExtrafort (long initialTime){
        super(initialTime);
    }

    public IEstatsVentilador sensor (boolean activar){
        if(super.fiTemps()) return Inactiu.getInactiu();
        if (!activar) return this;
        return new ActiuAmbVentiladorExtrafort(super.initTime);
    }

    public IEstatsVentilador botoVentilador (){
        if(super.fiTemps()) return Inactiu.getInactiu();
        return new ActiuAmbVentiladorExtrafort(super.initTime);
    }

    public String getTextEstat (){
        return "Ventilador actiu sense extrafort | Temporitzador: " + super.getTextTemporizador();
    }


}
