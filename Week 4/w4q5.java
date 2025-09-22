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
public class w4q5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter a number: ");
        double a = sc.nextInt();
        
        while(a>=10)
        {
            System.out.println(a/2);
            a = a/2;
        }
    }
    
}
