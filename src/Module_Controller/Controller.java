package Module_Controller;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.swing.JOptionPane;

public class Controller {

    List<Product> products;
    

    public Controller() {
        products = new ArrayList<>();
        StartAddProducts();
    }

    public void addProduct(String name, String serialCode, double price, int qty, String category) {
        Product p1 = new Product(name, serialCode, price, qty, category);
        products.add(p1);
        JOptionPane.showMessageDialog(null, "New product added");
    }

    public List<Product> getArray() {
        return products;
    }

    public void StartAddProducts() {
        products.add(new Product("bolt grip", "2004", 100, 200, "machine"));
        products.add(new Product("Cement", "1344", 1920, 60, "building"));
        products.add(new Product("nuts", "4567", 43, 2000, "civil"));
    }

    public Product searchDataGet(String name) {
        for (Product product : products) {
            if (product.name.equalsIgnoreCase(name)) {
                return product;
            }
        }
        JOptionPane.showMessageDialog(null, "Not found product");
        return null;
    }

    public void searchDataDelete(String name) {
        boolean found = false;
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.name.equalsIgnoreCase(name)) {
                iterator.remove(); // Safe removal
                found = true;
                JOptionPane.showMessageDialog(null, "product deleted");
                break; // Exit after removing
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(null, "Not found product");
        }

    }
    
    public void updateProduct(String name,String serial,double price,int quantity,String category){
        boolean a=false;
        
        for (Product product : products) {
            if (product.name.equalsIgnoreCase(name)) {
                product.name=name;
                product.serialCoode=serial;
                product.price=price;
                product.qty=quantity;
                product.category=category;
                a=true;
                JOptionPane.showMessageDialog(null, "product update");
            }
        }
        if(a == false){
           JOptionPane.showMessageDialog(null, "Not found product");
        }
        
    }
    
    
    public void addOrderList(String namee,String quantity){
        JOptionPane.showMessageDialog(null, "added to order list");
    }

    public void addOrderList(String namee, int quantity) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
