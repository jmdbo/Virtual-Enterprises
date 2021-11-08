/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 * @author jmdbo
 */
public class HashTextTest {
    // <Level 1>
    public static void main(String[] args){
        String myPassword = "Million2";
        try{
            System.out.printf("digesting %s--> %s\n", myPassword, shaTest(myPassword, "SHA1"));
        } catch(NoSuchAlgorithmException e){
            System.out.print("Algorithm requested not found!");
            System.out.print(e);
        }
    }
    // <Level 1>
    public static String shaTest(String input, String encodingAlgorithm) 
            throws NoSuchAlgorithmException {
        MessageDigest mDigest = MessageDigest.getInstance(encodingAlgorithm);
        byte[] result = mDigest.digest(input.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b:result){
            sb.append(Integer.toString((b & 0xff) + 0x100, 16).substring(1));
        }
        return sb.toString();
    }
}
