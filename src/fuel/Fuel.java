
package fuel;

import java.util.Scanner;
public class Fuel {

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        float price, total, liters;
       
        System.out.print ("Enter fuel price per liter: ");
        price = sc.nextFloat();
        
        
        System.out.print ("Enter liters purchased: ");
        liters = sc.nextFloat();

     
           total = price * liters;
        
           
        System.out.printf("Total fuel cost: %.2f\n", total);
           
  
                
        
        sc.close();
        
    }
}
    

