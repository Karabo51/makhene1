/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerstatus;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class HungerStatus {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Scanner hunger = new Scanner(System.in);
        
        System.out.println("Hi there, What is your name?");
        String name = hunger.nextLine();
        
        System.out.println("Hi" + name + "What is your favourite meal?");
        String favMeal = hunger.nextLine();
        
         System.out.println(name + "Are you hungry? (Yes/No)");
       String hungry =hunger.nextLine().toLowerCase();
       
   while (hungry.equals("yes")){
       System.out.println("You can take another bite of"+ favMeal);
       
       System.out.println( name + "Are you still hungry?");
       hungry =hunger.nextLine().toLowerCase();
       
       
   }       
        while(!hungry.equals("yes") && !hungry.equals("no")){
            
            System.out.println("Please select either Yes or No");
            System.out.println("Hi"+name + "Are you hungry? (Yes/No)");
            hungry = hunger.nextLine().toLowerCase();
            
            
            
            System.out.println( name + "Are you still hungry?");
            String hungry2 = hungry.toLowerCase();
            hungry2 = hunger.nextLine();
            hungry = hungry2;
        
        
        }
        System.out.println("Great!! You are now fullHave a great DAY");
    }
    
}
