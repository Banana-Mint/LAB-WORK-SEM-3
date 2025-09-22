/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg6;

/**
 *
 * @author moon
 */
public class w6q4
{
    public static void main(String[] args)
    {
        int arr[] = {22, 55, 73, 8, 12};
        int biggest = 0;
        int smallest = arr[1];
        
        for(int i = 0; i< arr.length; i++)
        {
            if (arr[i]>biggest)
                biggest = arr[i];
        }
        
        for(int i = 0; i<arr.length; i++)
        {
            if (arr[i]<smallest)
                smallest = arr[i];
        }
        
        System.out.println("Biggest = "+biggest);
        System.out.println("smallest = "+smallest);
                
    }
    
}
