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
public class HashFileTest {
    // <Level 2>
    public static void main(String[] args) {
        String hash = "97b2db1db24a26a029e58af95260e7bd8226accf4095b7326b7d1b41de5b5bbb";
        //String hash = "3cf8bed9fa02f7dbcc63af1d17848fc15ab556d929829e543435043135ce5aae";
        String path = "/Users/jmdbo/Downloads/jdk-17_windows-x64_bin.exe";
        try{
            boolean result = verifyChecksum(path, hash);
            if (result) {
                System.out.println("Parabéns, a sua versão do jdk é (quase 100% garantidamente) fidedigna...");
            } else {
                System.out.println("Cuidado, a sua versão do jdk está corrompida...");
            }
        } catch (NoSuchAlgorithmException e){
            System.err.print("Algorithm requested not found!");
            System.err.print(e);
        } catch (IOException e){
            System.err.println("File not found or inaccessible!");
            System.err.println(e);
        }
        
    }
    // <Level 2>
    public static boolean verifyChecksum(String file, String testChecksum)
            throws NoSuchAlgorithmException, IOException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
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
        
        String fileHash = sb.toString();
        System.out.println("File Hash calculated: "+fileHash);
        System.out.println("File Hash received: "+testChecksum);
        return fileHash.equals(testChecksum);
    }
}
