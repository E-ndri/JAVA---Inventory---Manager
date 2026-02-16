package javaapplication8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Product { 
    private String name; 
    private int quantity; 
    public Product(String name, int quantity) { 
        this.name = name; this.quantity = quantity; 
    } 
    public String getName() {
        return name; 
    } 
    public int getQuantity() { 
        return quantity; 
    } 
    public void setQuantity(int quantity) { 
        this.quantity = quantity; 
    } 
    @Override 
    public String toString() { 
        return "Produkti: " + name + " | Sasia: " + quantity; 
    } 
}

public class InventoryManager {
    private ArrayList<Product> inventory;

    public InventoryManager() {
        inventory = new ArrayList<>();
    }

    public void addProduct(String name, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Emri i produktit nuk mund të jetë bosh.");
            return;
        }
        if (quantity < 0) {
            System.out.println("Sasia nuk mund të jetë negative.");
            return;
        }
        String cleanName = name.trim();
        inventory.add(new Product(cleanName, quantity));
        System.out.println("Produkti \"" + cleanName + "\" u shtua me sukses.");
    }

    public void removeProduct(String name) {
    if (name == null || name.trim().isEmpty()) {
        System.out.println("Emri i produktit nuk mund të jetë bosh.");
        return;
    }

    String searchName = name.trim().toLowerCase();
    boolean removed = false;

    java.util.Iterator<Product> iterator = inventory.iterator();

    while (iterator.hasNext()) {
        Product p = iterator.next();

        if (p.getName().toLowerCase().equals(searchName)) {
            iterator.remove();
            removed = true;
            System.out.println("Produkti \"" + p.getName() + "\" u fshi.");
        }
    }

    if (!removed) {
        System.out.println("Nuk u gjet produkt me emrin \"" + name + "\".");
    }
}


    public void updateQuantity(String name, int newQuantity) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Emri i produktit nuk mund të jetë bosh.");
            return;
        }

        if (newQuantity < 0) {
            System.out.println("Sasia e re nuk mund të jetë negative.");
            return;
        }

        String searchName = name.trim().toLowerCase();
        boolean found = false;

        for (Product p : inventory) {
            if (p.getName().toLowerCase().equals(searchName)) {
                p.setQuantity(newQuantity);
                found = true;
                System.out.println("Sasia e produktit \"" + p.getName() + "\" u përditësua në " + newQuantity + ".");
            }
        }

        if (!found) {
            System.out.println("Nuk u gjet produkt me emrin \"" + name + "\".");
        }
    }

    public void searchProduct(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            System.out.println("Futni një term kërkimi të vlefshëm.");
            return;
        }

        String term = searchTerm.trim().toLowerCase();
        boolean found = false;

        System.out.println("\nRezultatet e kërkimit për \"" + searchTerm + "\":");
        for (Product p : inventory) {
            if (p.getName().toLowerCase().contains(term)) {
                System.out.println(" → " + p);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Asnjë produkt nuk përputhet me \"" + searchTerm + "\".");
        }
    }

    public void displayInventory() {
        if (inventory.isEmpty()) {
            System.out.println("Inventari është bosh.");
            return;
        }
        System.out.println("\nInventari aktual (" + inventory.size() + " produkte):");
        for (Product p : inventory) {
            System.out.println(" → " + p);
        }
    }

    public void sortByName() {
        Collections.sort(inventory, Comparator.comparing(Product::getName));
        System.out.println("Inventari u rendit sipas emrit (A–Z).");
    }

    public void sortByQuantity() {
        Collections.sort(inventory, Comparator.comparingInt(Product::getQuantity));
        System.out.println("Inventari u rendit sipas sasisë (nga më e vogla në më të madhe).");
    }

    
public static void main(String[] args) {
    InventoryManager manager = new InventoryManager();
    Scanner scanner = new Scanner(System.in);
    boolean running = true;

    while (running) {
        System.out.println("\n=== MENAXHIMI I INVENTARIT ===");
        System.out.println("1. Shto produkt");
        System.out.println("2. Shfaq inventarin");
        System.out.println("3. Rendit sipas emrit");
        System.out.println("4. Rendit sipas sasisë");
        System.out.println("5. Fshi produkt");
        System.out.println("6. Update sasi produkti");
        System.out.println("7. Kërko produkt");
        System.out.println("0. Dalje");
        System.out.print("\nZgjedhja juaj (0-7): ");

        int choice;
        try {
            choice = scanner.nextInt();
            scanner.nextLine(); 
        } 
        catch (Exception e) {
            System.out.println("Ju lutem futni një numër të vlefshëm.");
            scanner.nextLine();
            continue;
        }

        switch (choice) {
            case 1:
            System.out.print("Emri i produktit: ");
            String nameAdd = scanner.nextLine();
            System.out.print("Sasia: ");
            try {
                int qty = scanner.nextInt();
                scanner.nextLine();
                manager.addProduct(nameAdd, qty);
            } 
            
            catch (Exception e) {
                System.out.println("Sasia duhet të jetë numër i plotë.");
                scanner.nextLine();
            }
            break;

            case 2:
            manager.displayInventory();
            break;

            case 3:
            manager.sortByName();
            break;

            case 4:
            manager.sortByQuantity();
            break;

            case 5:
            System.out.print("Emri i produktit për fshirje: ");
            String toRemove = scanner.nextLine();
            manager.removeProduct(toRemove);
            break;

            case 6:
            System.out.print("Emri i produktit për update: ");
            String toUpdate = scanner.nextLine();
            System.out.print("Sasia e re: ");
            try {
                int newQty = scanner.nextInt();
                scanner.nextLine();
                manager.updateQuantity(toUpdate, newQty);
            } 
            
            catch (Exception e) {
                System.out.println("Sasia duhet të jetë numër i plotë.");
                scanner.nextLine();
            }
            break;

            case 7: 
            System.out.print("Shkruaj emrin ose pjesë të emrit për të kërkuar: ");
            String search = scanner.nextLine();
            manager.searchProduct(search);
            break;

            case 0:
            running = false;
            System.out.println("Mirëupafshim!");
            break;

            default:
            System.out.println("Opsion i panjohur. Provoni përsëri.");
        }
    }   

    scanner.close();
}

    private static class var {

        public var() {
        }
    }
  
    

}