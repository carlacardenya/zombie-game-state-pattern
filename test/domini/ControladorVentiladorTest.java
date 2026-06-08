package domini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ControladorVentiladorTest {

    private ControladorVentilador controlador1;
    private ControladorVentilador controlador2;

    @BeforeEach
    public void setUp(){
        controlador1= new ControladorVentilador(25.0, 24.0);
        controlador2 = new ControladorVentilador(25.0, 24.0);
    }

    @Test
    public void testEstatInicial(){
      assertEquals("Inactiu",controlador1.getTextEstat(),"L'estat inicial del controlador 1 ha de ser Inactiu");
      assertEquals("Inactiu",controlador2.getTextEstat(),"L'estat inicial del controlador 2 ha de ser Inactiu");

      controlador1.botoActivacio();

      assertNotEquals(controlador1.getTextEstat(),controlador2.getTextEstat(),"Modificar el controlador 1 no hauria d'afectar el controlador 2");
    }

    @Test
    public void testBotonsQuanEstatInactiu() {
        controlador1.botoVentilador();
        assertEquals("Inactiu",controlador1.getTextEstat(),"No hauria de canviar d'estat al pulsar el botó ventilador si està inactiu");

        controlador1.botoAugmentarTemperaturaDesitjada();
        assertEquals("Inactiu",controlador1.getTextEstat(),"No hauria d'augmentar la temperatura si està inactiu");

        controlador1.botoDisminuirTemperaturaDesitjada();
        assertEquals("Inactiu",controlador1.getTextEstat(),"No hauria de disminuir la temperatura si està inactiu");

        controlador1.setTemperaturaSensor(3.0);
        assertEquals("Inactiu",controlador1.getTextEstat(),"El sensor no hauria de canviar d'estat si està inactiu");
    }

    @Test
    public void testBotoVentilador() {
        controlador1.botoActivacio();
        assertTrue(controlador1.getTextEstat().contains("Ventilador actiu"), "L'estat ha de passar a ActiuAmbVentilador");

        controlador1.botoVentilador();
        assertTrue(controlador1.getTextEstat().contains("Ventilador Extra fort"), "L'estat ha de passar a ActiuAmbVentiladorExtrafort");

        controlador1.botoVentilador();
        assertEquals("Inactiu", controlador1.getTextEstat(), "L'estat ha de passar a Inactiu");
    }

    @Test
    public void testModificacióTempertauraSensor() {

        assertEquals("Inactiu", controlador1.getTextEstat(), "El controlador inicialment està Inactiu");

        controlador1.botoActivacio();
        assertTrue(controlador1.getTextEstat().contains("Ventilador actiu"), "L'estat ha de passar a ActiuAmbVentilador perquè la temperatura actual és de 25.0 i la desitjada és 24.0");

        controlador1.setTemperaturaSensor(-1.5);
        assertTrue(controlador1.getTextEstat().contains("Sense Ventilador"), "L'estat ha de passar a ActiuSenseVentilador(repòs) perquè la temperatura ja està per sota de la desitjada");

        controlador1.setTemperaturaSensor(2.0);
        controlador1.botoVentilador();
        assertTrue(controlador1.getTextEstat().contains("Ventilador Extra fort"), "L'estat ha de passar a ActiuAmbVentiladorExtrafort perquè quan es prem el boto ventilador estant actiu s'activa el mode extrafort");

        controlador1.setTemperaturaSensor(-2.0);
        assertTrue(controlador1.getTextEstat().contains("Ventilador actiu sense extrafort"), " Com la temperatura és la desitjada l'estat canvia a ActiuSenseVentiladorExtrafort");

        controlador1.botoVentilador();
        controlador1.botoVentilador();
        assertEquals("Inactiu", controlador1.getTextEstat(), "L'estat ha de passar a Inactiu perquè premem el botó ventilador");

    }

    @Test
    public void testBotonsTemperatura() {
        assertEquals("24.0",controlador1.getTemperaturaDesitjada(), "La temperatura desitjada ha de ser la del parametre, que es 24.0");

        controlador1.botoAugmentarTemperaturaDesitjada();
        assertEquals("24.5", controlador1.getTemperaturaDesitjada(), "La temperatura desitjada ha de pujar a 24.5");

        controlador1.botoDisminuirTemperaturaDesitjada();
        assertEquals("24.0", controlador1.getTemperaturaDesitjada(), "La temperatura desitjada ha de disminuir a 24.0");
    }

    @Test
    public void testBotoActivacióITemporització() {
        controlador1.botoActivacio();
        assertNotEquals("Inactiu", controlador1.getTextEstat(), "El controlador està engegat");

        controlador1.botoActivacio();
        assertNotEquals("Inactiu", controlador1.getTextEstat(), "El ventilador no s'ha d'apagar si prenem al botó activació estant el controlador engegat");
    }

}
