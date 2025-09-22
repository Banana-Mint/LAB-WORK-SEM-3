/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg6;

/**
 *
 * @author moon
 */
import java.util.Scanner;
public class w6q2
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = scn.nextInt();
        boolean isprime = true;
        
        for(int i=2; i<a; i++)
        {
            if(a%i==0)
                isprime = false;
         
        }
        
        if(isprime)
            System.out.println("Prime");
        else
            System.out.println("Not Prime");
        
    }
}
