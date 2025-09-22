/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg6;

/**
 *
 * @author moon
 */
import java.util.Scanner;
public class w6q6
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
       
        int index = -1;
        int arr[] = {1, 5, 17, 2, 7};
        System.out.println("Enter the number to search: ");
        int key = scn.nextInt();
        
        for(int i = 0; i<=arr.length-1; i++)
        {
            if(arr[i] == key)
            {
                index = i;
                break;
            }
           
            
        }
        System.out.println("Found at index: "+index);
        
    }
}
