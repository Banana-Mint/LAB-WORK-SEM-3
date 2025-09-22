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
public class w4q9
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Year");
        int y = sc.nextInt();
        
        if((y%4==0 && y%100!=0) || (y%400==0))
            System.out.println("Leap");
        else
            System.out.println("Not Leap");
    
    }
    
}
