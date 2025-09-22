/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.sessional.pkg1.prac.week.pkg4;

/**
 *
 * @author moon
 */
public class w4q7
{
    public static void main(String[] args)
    {
        int a = 6;
        int b = 7;
        int c = 10;
        int d = 1;
        
        int smallest = 0;
        
        if(a<b && a<c && a<d)
            smallest = a;
        else if(b<a && b<c && b<d)
            smallest = b;
        else if(c<a && c<b && c<d)
            smallest = c;
        else
            smallest = d;
        
        System.out.println("smallest = "+smallest);
    }
}
