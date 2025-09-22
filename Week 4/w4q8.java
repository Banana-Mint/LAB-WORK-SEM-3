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
public class w4q8
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        
        for(int i = 1; i<=n; i++)
        {
            if(i%2 == 0)
                sum = sum+i;
        }
         
        System.out.println("Sum of all even numbers till N = "+sum);
    }
}
