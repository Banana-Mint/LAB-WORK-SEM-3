/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg6;

/**
 *
 * @author moon
 */
public class w6q8
{
    public static void main(String[] args)
    {
        int arr[] = {1, 22, 5, 17, 2};
        
        int largest = arr[0];
        int secondlargest = arr[0];
        
        for(int i=1; i<=arr.length-1; i++)
        {
            if(arr[i]>largest)
            {
            
                secondlargest = largest;
                largest = arr[i];
            }
                else if(arr[i]>secondlargest)
                {
                    secondlargest = arr[i];
                }    
        }
        System.out.println("second largest: "+secondlargest);
    }
}
