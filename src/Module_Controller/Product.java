package Module_Controller;

public class Product {
    public String name;
    public String serialCoode;
    public double price;
    public int qty;
    public String category;
    
    
    public Product(String name,String serialCode,double price,int qty,String category){
        this.name=name;
        this.serialCoode=serialCode;
        this.price=price;
        this.qty=qty;
        this.category=category;
    }
    
}
