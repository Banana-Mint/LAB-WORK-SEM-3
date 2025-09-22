/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab.sessional.pkg1.prac.week.pkg5;

/**
 *
 * @author moon
 */
public class w5q2
{
    public static void main(String[] args)
    {
        int a[] = {1, 3, 5, 7};
        int sum = 0;
        
        for(int i = 0; i<a.length; i++)
        {
            sum = a[i] + sum;
        }
        
        
        System.out.println("Sum -> "+sum);
    }
    
}
