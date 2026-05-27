public class TiburonAzul extends CriutaraMarina implements SonarBiologico {
    public TiburonAzul(String codigoIdentificador, int edad, int nivelEnergia) {
        super(codigoIdentificador, edad, nivelEnergia);
    }

    @Override
    public void alimenarse() {
        System.out.println(" Cazando en bancos de peces pequeños...");
    }

    @Override
    public void emitirPulsoSonar() {
        System.out.println("Pulso electromagnético de caza enviado. Presas localizadas");
    }
}
