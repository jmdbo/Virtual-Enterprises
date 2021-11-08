/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package security;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import static security.HashFileTest.verifyChecksum;
import static security.HashTextTest.shaTest;
import security.RsaExample;
import static security.RsaExample.decrypt;
import static security.RsaExample.encrypt;
import static security.RsaExample.generateKeyPair;
import static security.RsaExample.getKeyPairFromKeyStore;
import static security.RsaExample.sign;
import static security.RsaExample.verify;
import static security.RsaExample.keyToString;

/**
 *
 * @author jmdbo
 */
public class Lab3 {
    public static void main(String[] args){
        /********************** LEVEL 1 **********************/
        System.out.println("<Level 1>");
        String myPassword = "Million2";
        try{
            System.out.printf("digesting %s --> %s\n", myPassword, shaTest(myPassword, "SHA1"));
        } catch(NoSuchAlgorithmException ex){
            System.out.print("Algorithm requested not found!");
            System.out.print(ex);
        }
        System.out.println();
        /********************** LEVEL 1 **********************/


        /********************** LEVEL 2 **********************/
        System.out.println("<Level 2>");
        //String hash = "97b2db1db24a26a029e58af95260e7bd8226accf4095b7326b7d1b41de5b5bbb";
        String hash = "ef1d451bd3f0ce46fbc4ff69de727737396894d4dde87e388906afe1fea672ca";
        String path = "/Users/jmdbo/Downloads/Lusiadas.pdf";
        System.out.println("File path under analysis: "+path);
        try{
            boolean result = verifyChecksum(path, hash);
            if (result) {
                System.out.println("Your document looks trustworthy...");
            } else {
                System.err.println("Caution, your document looks corrupted...");
            }
        } catch (NoSuchAlgorithmException ex){
            System.err.print("Algorithm requested not found!");
            System.err.print(ex);
        } catch (IOException ex){
            System.err.println("File not found or inaccessible!");
            System.err.println(ex);
        }
        System.out.println();
        /********************** LEVEL 2 **********************/
        
        /********************** LEVEL 3 **********************/
        //<Level 3>
        System.out.println("<Level 3>");
        try{
            //First generate a public/private key pair and let's print them
            KeyPair pair = generateKeyPair();
            //KeyPair pair = getKeyPairFromKeyStore();
            System.out.println("Private key: "+ keyToString(pair.getPrivate().getEncoded()));
            System.out.println("Public key: "+ keyToString(pair.getPublic().getEncoded()));
            
            //Our secret message
            String message = "the answer to life the universe and everything";
            
            //Encrypt the message and print it
            String cipherText = encrypt(message, pair.getPublic());
            System.out.println("Cipher Text: "+cipherText);
            
            //Now decrypt it
            String decipheredMessage = decrypt(cipherText, pair.getPrivate());
            
            System.out.println("Deciphered Text: "+decipheredMessage);
            
            //Let's sign our message
            String signature = sign(message, pair.getPrivate());
            
            //Let's check the signature
            boolean isCorrect = verify(message, signature, pair.getPublic());
            System.out.println("Signature correct: " + isCorrect);
            
        } catch(NoSuchAlgorithmException ex){
            System.err.print("Algorithm requested not found!");
            Logger.getLogger(Lab3.class.getName()).log(Level.SEVERE, null, ex);
        } catch(InvalidKeyException ex){
            System.err.print("Invalid Key used!");
            Logger.getLogger(Lab3.class.getName()).log(Level.SEVERE, null, ex);
        } catch(SignatureException ex){
            System.err.print("Signature error!");
            Logger.getLogger(Lab3.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IllegalBlockSizeException ex) {
            Logger.getLogger(Lab3.class.getName()).log(Level.SEVERE, null, ex);
        } catch (BadPaddingException ex) {
            Logger.getLogger(Lab3.class.getName()).log(Level.SEVERE, null, ex);
        }catch (NoSuchPaddingException ex) {
            Logger.getLogger(Lab3.class.getName()).log(Level.SEVERE, null, ex);
        }
        /********************** LEVEL 3 **********************/ 
        /********************** LEVEL 3 **********************/
    }
    
}
