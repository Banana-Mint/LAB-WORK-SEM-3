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
public class w4q6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a letter: ");
        char let = sc.next().charAt(0);
        
        if(let == 'A' || let == 'E' || let == 'I' || let == 'O' || let == 'U')
            System.out.println("Vowel");
        else
            System.out.println("consonant");
    }
    
}
