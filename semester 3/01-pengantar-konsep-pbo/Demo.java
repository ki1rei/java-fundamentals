public class Demo {
    public static void main(String[] args) {

        Pensil pensil = new Pensil("Hitam","Pensil Umum",17);

        PensilKayu pensilKayu = new PensilKayu("Kuning","Pensil Kayu",18,"Cedar","HB");

        PensilMekanik pensilMekanik = new PensilMekanik("Hitam","Pensil Mekanik",15,0.5,3);

        Digicam digicam = new Digicam(20,32,80);

        Kalimba kalimba = new Kalimba(17,"Transparan","Akrilik");


        System.out.println("Pensil: ");
        pensil.menulis();
        pensil.meraut(1);
        pensil.checkCondition();
        pensil.printInfo();
        System.out.println();


        System.out.println("Pensil Kayu: ");
        pensilKayu.menulis();
        pensilKayu.checkTingkatKekerasan();
        pensilKayu.checkJenisKayu();
        pensilKayu.printInfo();
        System.out.println();


        System.out.println("Pensil Mekanik: ");
        pensilMekanik.menulis();
        pensilMekanik.gunakanIsi();
        pensilMekanik.isiUlang(2);
        pensilMekanik.printInfo();
        System.out.println();


        System.out.println("Digicam: ");
        digicam.ambilFoto();
        digicam.hapusFoto(1);
        digicam.checkMemory();
        digicam.printInfo();
        System.out.println();


        System.out.println("Kalimba: ");
        kalimba.petik();
        kalimba.checkMaterial();
        kalimba.checkTuts(10);
        kalimba.printInfo();
        System.out.println();
    }
}
