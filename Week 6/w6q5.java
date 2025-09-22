/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg6;

/**
 *
 * @author moon
 */
public class w6q5
{
    public static void main(String[] args)
    {
        
        int n;
        
        for(n=2; n<=100; n++)
        {
            boolean isprime = true;
            for(int i = 2; i < n; i++)
            {
                if(n%i == 0)
                    isprime = false;
            }
            
            if (isprime)
            System.out.println(n+ " ");
        }
       

    }
}
