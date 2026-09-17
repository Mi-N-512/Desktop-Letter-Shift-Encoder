/*Contributor 06/08/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package encodechar;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class EncodeChar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         char ch = JOptionPane.showInputDialog ("Enter a character to encode").toLowerCase().charAt(0);
         while (Character.isLetter(ch))
         {
         if (ch == 'z')          {System.out.println ('a');
            } 
            else
            {int asciiValue = (int) ch + 1; 
               char encodedChar = (char) asciiValue;
               System.out.println (encodedChar); }
            ch = JOptionPane.showInputDialog ("Enter a character to encode").toLowerCase().charAt(0);
    }
    
}
}