/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 * @author jmdbo
 */
public class HashFileEncode {
    // <Level 2>
    public static void main(String[] args){
        //Define the path for the file to be hashed
        String file = "/Users/jmdbo/Downloads/Lusiadas.pdf";
        try{
            //Print the hash and the file path
            System.out.printf("digesting file %s--> %s\n", file, computeHash(file, "SHA-256"));
        } catch(NoSuchAlgorithmException e){
            System.err.println("Algorithm requested not found!");
            System.err.println(e);
        } catch(IOException e){
            System.err.println("File not found or inaccessible!");
            System.err.println(e);
        }
    }
    // <Level 2>
    public static String computeHash(String file, String encodingAlgorithm) 
            throws NoSuchAlgorithmException, IOException{
        //Get the message digest object
        MessageDigest md = MessageDigest.getInstance(encodingAlgorithm);
        //Open the file
        FileInputStream fis = new FileInputStream(file);
        //Define variables to read the file
        byte[] data = new byte[1024];
        int read = 0;
        //Read the file until EOF and feed it to the hashing algorithm
        while((read = fis.read(data)) != -1) {
            md.update(data, 0, read);
        }
        //Get the final hash
        byte[] hashBytes = md.digest();
        //And convert it to a hex string
        StringBuilder sb = new StringBuilder();
        for(byte b: hashBytes){
            sb.append(Integer.toString((b & 0xff) + 0x100, 16).substring(1));
        }
        return sb.toString();
    }
}
