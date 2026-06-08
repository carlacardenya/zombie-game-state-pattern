package PatroEstats;

final class Inactiu implements IEstatsVentilador{

    private static Inactiu estatUnic= new Inactiu();

    private Inactiu(){}

    public static Inactiu getInactiu(){
        return estatUnic;
    }
    @Override
    public String getTextEstat() {
        return "Inactiu";
    }

    @Override
    public IEstatsVentilador sensor(boolean activar) {
        return this;
    }

    @Override
    public IEstatsVentilador botoVentilador() {
        return this;
    }

    @Override
    public IEstatsVentilador botoActivacio() {
        return new ActiuAmbVentilador(System.currentTimeMillis());
    }
}
