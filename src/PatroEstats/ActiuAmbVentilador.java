package PatroEstats;

public class ActiuAmbVentilador extends Actiu {

public ActiuAmbVentilador (){
    super();
}

public ActiuAmbVentilador (long initialTime){
    super(initialTime);
}

public IEstatsVentilador sensor (boolean activar){
if(fiTemps()){
    return Inactiu.getInactiu();
}
    if (activar) return this;
return new ActiuSenseVentilador(super.initTime);
}

public IEstatsVentilador botoVentilador (){
    if(fiTemps()){
        return Inactiu.getInactiu();
    }
return new ActiuAmbVentiladorExtrafort(super.initTime);
}

public String getTextEstat (){
   return "Ventilador actiu | Temporitzador: " + super.getTextTemporizador();
}

}
