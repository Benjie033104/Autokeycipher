package AutoKeyCipher;
import java.util.Scanner;
public class AutoKeyCipher {
public static String Encrypt(String plaintext,int key){
    StringBuilder ciphertext= new StringBuilder();
    int currentKey=key;
    for(char ch:plaintext.toCharArray()){
        if(Character.isLetter(ch)){
            int shift=currentKey % 26;
            char encrypted;
            if(Character.isUpperCase(ch)){
                encrypted = (char)((ch-'A'+shift)%26+'A');     
            }
            else{
                encrypted = (char)((ch-'a'+shift)%26+'a');
            }
            ciphertext.append(encrypted);
            currentKey=Character.toLowerCase(ch)-'a';
        }else{
            ciphertext.append(ch);
        }
    }
    return ciphertext.toString();
}
public static String Decrypt(String cipherText, int key){
    StringBuilder plainText = new StringBuilder();
    int currentKey = key;
    for(char ch:cipherText.toCharArray()){
        if (Character.isLetter(ch)){
            int shift = currentKey %26;
            char decrypted;
            if(Character.isUpperCase(ch)){
                decrypted=(char )((ch-'A'-shift+26)%26+'A');
            }
            else{
            decrypted=(char)((ch-'a'-shift+26)%26+'a');
        }
            plainText.append(decrypted);
            currentKey=Character.toLowerCase(decrypted)-'a';
        }
        else{
            plainText.append(ch);
        }
    }
    return plainText.toString();
}
    
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter Plaintext: ");
       String plaintext =sc.nextLine();
       System.out.print("Enter numeric key: ");
       int key= sc.nextInt();
       String cipher =Encrypt(plaintext,key);
       System.out.println("Ciphertext: "+ cipher);
       String decrypted = Decrypt(cipher,key);
       System.out.println("Decrypted back:  "+ decrypted);
       sc.close();
    }
    
}
