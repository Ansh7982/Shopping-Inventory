package ProductMain;

import ProductDetail.ProductDetail;
import ProductService.Service;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int choice=0;
        Service service= new Service();
        System.out.println("\n=== Shopping Inventory System ===");
        System.out.println("1. Add Product");
        System.out.println("2. View Products");
        System.out.println("3. Delete Product");
        System.out.println("4. Ship Product");
        System.out.println("5. Exit");


        while(choice!=5){
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice){
                case 1:
                    System.out.print("Enter Product Name: ");
                    String name = sc.next();
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Product Quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter Warehouse Rack Location: ");
                    String location = sc.next();

                    ProductDetail p = new ProductDetail(id,name,qty,price,location);
                    service.addProductDetail(p);
                    break;
                case 2:
                    service.viewProductDetail();
                    break;

                case 3:
                    System.out.print("Enter Product ID to delete: ");
                    int delId = sc.nextInt();
                    service.deleteProduct(delId);
                    break;

                case 4:
                    System.out.print("Enter Product ID to ship: ");
                    int shipId = sc.nextInt();
                    System.out.print("Enter quantity to ship: ");
                    int shipQty = sc.nextInt();
                    service.shipProduct(shipId, shipQty);
                    break;
                case 5:
                    System.out.println(" Exiting... Thank you for using the system!");
                    break;

                default:
                    System.out.println(" Invalid choice. Try again.");

            }
        }

    }

}
