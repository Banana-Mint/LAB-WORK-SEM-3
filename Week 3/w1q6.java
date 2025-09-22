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
public class w1q6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 1st Number: ");
        int a = sc.nextInt();
        System.out.println("Enter 2nd Number: ");
        int b = sc.nextInt();
        int temp;
        System.out.println("1st Num -> "+a+" 2nd Num -> "+b);
        
        temp = a;
        a = b;
        b = temp;
        
        System.out.println("Swapped 1st Num -> "+a+" Swapped 2nd Num -> "+b);
    }
}

