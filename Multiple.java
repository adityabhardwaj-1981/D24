/* This code is for print the common multiple of a and b till n */

import java.util.*;
public class Multiple {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();
        for(int i=1;i<=n;i++){
            if(i%a==0 && i%b==0){
                System.out.println(i);
            }
        }

    }
    
}
