public class InstrumenTest {
    
    public static void main(String[] args) {
        System.out.println("======alat musik======");
        Instruments gitar = new Instruments( "gitar" , 900.000);
        Instruments pianika = new Instruments("pianika", 100.000);
        
        gitar.display();
        System.out.println();
        pianika.display();

        
    }
}

