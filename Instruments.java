public class Instruments {
    
    private String name;
    private Double price;

    public Instruments(String name, Double price) {
        this.name = name;
        this.price  = price;
    
    }
    public void display(){
        System.out.println("Name : " + name);
        System.out.println("Price: " + price);
    }
    
        
    }

