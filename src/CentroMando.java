import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class CentroMando {
    public static void main(String[] args) {
      CriutaraMarina c1 = new ballenaCarguera("ME-uyt",90,100,200);
      CriutaraMarina c2 = new DelfinMular("NDHF-7863",45,90);
      CriutaraMarina c3 = new TiburonAzul("MDJF-yeye",76,89);
        ArrayList<CriutaraMarina> lista =  new ArrayList<>();
        lista.add(c1);
        lista.add(c2);
        lista.add(c3);
        System.out.println("ALIMENTOS DE LAS CRIUTURAS MARINAS");
        for(CriutaraMarina c:lista){
            c.alimenarse();
        }

        ArrayList<SonarBiologico> lista2 = new ArrayList<>();
        TiburonAzul t1 = new TiburonAzul("MDJF-yeye",90,100);
        DelfinMular d1 = new DelfinMular("NDHF-7863",45,90);
        lista2.add(d1);
        lista2.add(t1);
        System.out.println("---OSNADOR BIOLOGICo----------");
        for(SonarBiologico s:lista2){
            s.emitirPulsoSonar();
        }

        ballenaCarguera b1 = new ballenaCarguera("jhdskjh-sij",990,92,2000);
        System.out.println("-----BALLENA COMIDA---");
        b1.registrarIngesta(10);
        b1.registrarPulso(100,"placton");
    }
}