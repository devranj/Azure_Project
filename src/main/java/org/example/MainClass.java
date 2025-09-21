package org.example;

import java.util.Scanner;

public class MainClass {
     public static  void main (String [] args){

         String ip = "ABABCABABCD";
         char[] array= ip.toCharArray();

         String op =  String.valueOf(array[0]);

         //System.out.println(op);
         String temp ="";
         for(int i =1; i< array.length;i++){
            // System.out.println(i);

             if (op.equalsIgnoreCase(String.valueOf(array[i]))){

                 temp = op + "*";
                 System.out.println(String.valueOf(array[i])  + " temp "  + temp);
////                 op = temp;
//                 System.out.println("+++ "+ op);

             }else {
                temp =  op + String.valueOf(array[i]);

                System.out.println(temp);

                Scanner scanner = new Scanner(System.in);
                inputvalue= scanner.next();
                 System.out.println("Print the value of");



             }

         }
     }

}
