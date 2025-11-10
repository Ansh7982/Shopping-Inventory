package ProductService;

import ProductDetail.ProductDetail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Service {
    private List<ProductDetail> productlist = new ArrayList<>();


    public void addProductDetail(ProductDetail pro) {
        productlist.add(pro);
        System.out.println(" Product Added Successfully: " + pro.getName()
                + " (stored in Rack " + pro.getLocation() + ")");
    }


    public void viewProductDetail() {
        if (productlist.isEmpty()) {
            System.out.println(" No products available in inventory.");
            return;
        }

        System.out.println("\n---  Product Inventory ---");
        for (ProductDetail pro : productlist) {
            System.out.println("Name: " + pro.getName());
            System.out.println("ID: " + pro.getId());
            System.out.println("Price: " + pro.getPrice());
            System.out.println("Quantity: " + pro.getQty());
            System.out.println("Location: " + pro.getLocation());
            System.out.println("---------------------------");
        }
    }


    public void deleteProduct(int id) {
        Iterator<ProductDetail> iterator = productlist.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            ProductDetail product = iterator.next();
            if (product.getId() == id) {
                iterator.remove();
                System.out.println(" Product Deleted Successfully: " + product.getName());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(" Invalid Product ID! Product not found.");
        }
    }


    public void shipProduct(int id, int qty) {
        boolean found = false;

        for (ProductDetail pro : productlist) {
            if (pro.getId() == id) {
                found = true;
                if (pro.getQty() >= qty) {
                    pro.setQty(pro.getQty() - qty);
                    System.out.println(" Shipped " + qty + " units of " + pro.getName());
                    System.out.println("Remaining stock: " + pro.getQty());
                } else {
                    System.out.println(" Not enough stock! Available: " + pro.getQty());
                }
                break;
            }
        }

        if (!found) {
            System.out.println(" Invalid Product ID! Product not found.");
        }
    }
}
