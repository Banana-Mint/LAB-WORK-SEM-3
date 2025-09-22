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
public class w6q9
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        
        System.out.println("Enter number up until we print the sequence to: ");
        int n = scn.nextInt();
        int a = 0;
        int b = 1;
        
        for(int i = 2; i<=n; i++)
        {
            System.out.println(a+" ");
            int next = a+b;
            a=b;
            b = next; 
        }
        
    }
}
