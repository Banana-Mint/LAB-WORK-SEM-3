/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.sessional.pkg1.prac;

/**
 *
 * @author moon
 */
import java.util.Scanner;
public class w1q4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.println("Enter 1st Number");
        int num1 = sc.nextInt();
        
        System.out.println("Enter 2nd Number");
        int num2 = sc.nextInt();
        
        System.out.println("Enter 3rd Number");
        int num3 = sc.nextInt();
        
        int sum = num1+num2+num3;
        int avg = sum/3;
        
        System.out.println("Average -> "+avg);
    
    }
}
