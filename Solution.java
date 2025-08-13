import java.io.*;
import java.util.*;
import java.security.*;

public class Solution {

    public static void main(String[] args){
       try{
            Scanner sc = new Scanner(System.in);
            String s = sc.nextLine();
            
            sc.close();
            
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(s.getBytes());
            
            byte[] digest = md.digest();
            StringBuilder hexString = new StringBuilder();
            for(byte b: digest){
                String hex = Integer.toHexString(0xff & b);
                if(hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            
            System.out.println(hexString.toString());
            
       }catch (NoSuchAlgorithmException e){
            System.err.println("Error occurs : "+ e.getMessage());
       }
       
       
    }
}

