package BridgeLabz;

import java.util.*;

public class onlineCart {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Product menu is:- ");
        System.out.println("1. Jeans");
        System.out.println("2. Shirt");
        System.out.println("3. Kurti");
        System.out.println("4. Suits");


        int product = sc.nextInt();
        switch(product){
            case 1: System.out.println("1. Jeans");
            break;
            case 2: System.out.println("2. Shirt");
            break;
            case 3: System.out.println("3. Kurti");
            break;
            case 4: System.out.println("4. Suits");
            break;
            default:
            System.out.println("Not Available");
        }
        
        System.out.println("Enter the no. of products you want to add in your list:- ");
        int n = sc.nextInt();
        int []arr = new int[n];
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }

        int total_amount = 0;
        for(int i=0; i<arr.length; i++){
            total_amount += arr[i];
        }
        System.out.println(total_amount);

        if(total_amount > 5000){
            System.out.println("Congratulations! there is a discout");
        }
        else{
            System.out.println("No Discount");
        }

        
        }

    }

