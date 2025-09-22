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
public class w1q5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 1st point");
        int p1 = sc.nextInt();
        System.out.println("Enter 2nd point");
        int p2 = sc.nextInt();
        
        int dist = p2 - p1;
        
        System.out.println("Point 1 -> "+p1+" Point 2 -> "+p2);
        System.out.println("Distance b/w them -> "+dist);
    }
}

