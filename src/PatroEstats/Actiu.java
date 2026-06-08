package PatroEstats;

public abstract class Actiu implements IEstatsVentilador{
    protected long initTime;
    public final long DURATION= 7000;
    public Actiu(long initTime){
        this.initTime=initTime;
    }
    public Actiu(){
        initTime= System.currentTimeMillis();
    }

    public IEstatsVentilador botoActivacio(){
        initTime=System.currentTimeMillis();
        return this;
    }

    protected String getTextTemporizador(){
        if((DURATION-(System.currentTimeMillis()-initTime))/1000>0){
        return ((DURATION-(System.currentTimeMillis()-initTime))/1000) + " segons";}
        return 0 + " segons";
    }
    protected boolean fiTemps(){
        return (DURATION-(System.currentTimeMillis()-initTime))<=0;
    }
}
