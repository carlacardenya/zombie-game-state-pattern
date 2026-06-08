package PatroEstats;

public interface IEstatsVentilador {
    public static IEstatsVentilador getEstatInicial(){
        return Inactiu.getInactiu();
    }
    public String getTextEstat();
    public IEstatsVentilador sensor(boolean activar);
    public IEstatsVentilador botoVentilador();
    public IEstatsVentilador botoActivacio();

}
