/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.sessional.pkg1.prac.week.pkg4;

/**
 *
 * @author moon
 */
import java.util.Scanner;
public class w4q2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 1st Number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter 2nd Number: ");
        int num2 = sc.nextInt();
        System.out.println("Enter 3rd Number: ");
        int num3 = sc.nextInt();
        
        int biggest = 0;
        
        if(num1>num2 && num1>num3)
            biggest = num1;
        else if(num2>num1 && num2>num3)
            biggest = num2;
        else
            biggest = num3;

        System.out.println("Biggest = "+biggest);
    }
}
