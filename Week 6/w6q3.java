/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week.pkg6;

/**
 *
 * @author moon
 */
public class w6q3
{
    public static void main(String[] args)
    {
        
    
    int arr[] = {1, 2, 3, 4, 5};
    int temp;
    
    temp = arr[0];
    arr[0] = arr[arr.length-1];
    arr[arr.length-1] = temp;
    
    for(int i = 0; i<arr.length; i++)
    {
        System.out.println(arr[i]+" ");
    }


    
}
    
}
