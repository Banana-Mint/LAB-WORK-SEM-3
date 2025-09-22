/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.sessional.pkg1.prac.week.pkg5;



/**
 *
 * @author moon
 */
import java.util.Scanner;
public class w5q4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter nth term: ");
         int n = sc.nextInt();
         double  sum = 0;
         
         for(int i = 1; i<=n; i++)
         {
             sum = 1.0/i + sum;
         }
         System.out.println("Sum = "+sum);
    }
    
}
    

