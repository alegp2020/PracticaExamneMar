public abstract class CriutaraMarina {
    private String codigoIdentificador;
    private int edad;
    private int nivelEnergia;

    public CriutaraMarina(String codigoIdentificador, int edad, int nivelEnergia) {
        this.codigoIdentificador = codigoIdentificador;
        this.edad = edad;
        this.nivelEnergia = nivelEnergia;
    }

    public abstract void alimenarse();
}
