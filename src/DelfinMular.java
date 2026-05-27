public class DelfinMular extends CriutaraMarina implements SonarBiologico{
    public DelfinMular(String codigoIdentificador, int edad, int nivelEnergia) {
        super(codigoIdentificador, edad, nivelEnergia);
    }
    public void alimenarse(){
        System.out.println("Filtrando krill y jugando con la marea...");
    }

    @Override
    public void emitirPulsoSonar() {
        System.out.println("Eco-clic de alta frecuencia activado. Mapeando entorno");
    }
}
