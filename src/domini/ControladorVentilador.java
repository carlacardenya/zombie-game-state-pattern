package domini;

import PatroEstats.Actiu;
import PatroEstats.IEstatsVentilador;

public class ControladorVentilador {

    // TODO: implementar el controlador del ventilador, seguint les indicacions del document de la pràctica
    private IEstatsVentilador estat;
    private double temperaturaDesitjada;
    private double temperaturaSensor;

    public ControladorVentilador(double temperaturaSensor, double temperaturaDesitjada) {
        this.temperaturaSensor = temperaturaSensor;
        this.temperaturaDesitjada = temperaturaDesitjada;
        this.estat= IEstatsVentilador.getEstatInicial();

    }

    public void botoAugmentarTemperaturaDesitjada() {
      temperaturaDesitjada+=0.5;
      this.estat = this.estat.sensor(activarVentilador());
    }

    public void botoDisminuirTemperaturaDesitjada() {
        temperaturaDesitjada-=0.5;
        this.estat = this.estat.sensor(activarVentilador());
    }

    public void botoActivacio() {
        this.estat= estat.botoActivacio();
    }

    public void botoVentilador() {
        this.estat= estat.botoVentilador();
    }

    private boolean activarVentilador (){
        if(AireCondicionat.isEstiu()){
            return this.temperaturaSensor>this.temperaturaDesitjada;
        }
        else{
            return this.temperaturaSensor<this.temperaturaDesitjada;
        }
    }

    public void setTemperaturaSensor(double variacio) {
        temperaturaSensor+=variacio;
        this.estat = this.estat.sensor(activarVentilador());
    }

    public String getTemperaturaSensor() {
        return Double.toString(this.temperaturaSensor);
    }

    public String getTemperaturaDesitjada() {
        return Double.toString(this.temperaturaDesitjada);
    }

    public String getTextEstat() {
        return this.estat.getTextEstat();
    }
}
