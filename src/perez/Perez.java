
package perez;

import java.util.Scanner;

public class Perez {

    
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter fuel price per liter: ");
        float price = sc.nextFloat();
        System.out.print("Enter liters purchased: ");
        float purchased = sc.nextFloat();
        
        float total;
        
        total = price * purchased;
        
        System.out.println("Total fuel cost: "+total);
    }
    
}
