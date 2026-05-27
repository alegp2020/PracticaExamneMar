public class ballenaCarguera extends CriutaraMarina{
    private int metrosCubicosCapacidad;

    public ballenaCarguera(String codigoIdentificador, int edad, int nivelEnergia, int metrosCubicosCapacidad) {
        super(codigoIdentificador, edad, nivelEnergia);
        this.metrosCubicosCapacidad = metrosCubicosCapacidad;
    }

    @Override
    public void alimenarse() {
        System.out.println("Absorbiendo toneladas de plancton en la superficie..." );
    }

    public void registrarIngesta(int numeroCalamares){
        System.out.println(" Se a comido: " + numeroCalamares);
    }
    public void registrarPulso(int  toneladasComida, String tipoAlimento){
        System.out.println("Las toneladas ingeredas han sido: " + toneladasComida+ " con el tipo de alimento: " + tipoAlimento );
    }
}
