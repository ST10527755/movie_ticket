package com.mycompany.movie_ticket;
import java.util.Scanner;

public class Movie_ticket {

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in); 
        String movie1 = "Avengers";
        String movie2 = "Batman";
        String movie3 = "Spiderman";

        double price1 = 50;
        double price2 = 50;
        double price3 = 50;

        
        System.out.println("Choose a movie:");
        System.out.println("1. " + movie1 + " (R" + price1 + ")");
        System.out.println("2. " + movie2 + " (R" + price2 + ")");
        System.out.println("3. " + movie3 + " (R" + price3 + ")");

        
        System.out.print("Enter movie number: ");
        int choice = input.nextInt();

        System.out.print("How many people are watching? ");
        int people = input.nextInt();
 
        
        double result1 = totalCost(50,3);
    System.out.println("total Cost " + result1 );
    }

    public static double totalCost(int choice ,int people) 
 {
      
     double totalCost = choice * people;
         double result1 = totalCost;
    return totalCost ;
    
             
 
 }

    
    
        
    }
        
        
        
        
        

               
    
    
    
    
    
   

   
   

      
        
    
    
    
    
    
    
    
    
    
    
   

