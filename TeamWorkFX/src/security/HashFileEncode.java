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
    public static void main(String[] args){
        String file = "/Users/jmdbo/Downloads/Lusiadas.pdf";
        try{
            System.out.printf("digesting file %s--> %s\n", file, computeHash(file, "SHA-256"));
        } catch(NoSuchAlgorithmException e){
            System.err.println("Algorithm requested not found!");
            System.err.println(e);
        } catch(IOException e){
            System.err.println("File not found or inaccessible!");
            System.err.println(e);
        }
    }
    
    public static String computeHash(String file, String encodingAlgorithm) 
            throws NoSuchAlgorithmException, IOException{
        MessageDigest md = MessageDigest.getInstance(encodingAlgorithm);
        FileInputStream fis = new FileInputStream(file);
        
        byte[] data = new byte[1024];
        int read = 0;
        while((read = fis.read(data)) != -1) {
            md.update(data, 0, read);
        }
        byte[] hashBytes = md.digest();
        
        StringBuilder sb = new StringBuilder();
        for(byte b: hashBytes){
            sb.append(Integer.toString((b & 0xff) + 0x100, 16).substring(1));
        }
        return sb.toString();
    }
}
