import java.util.Scanner;

public class CaesarCipher {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);

        System.out.println("Enter the plaintext: ");
        String plaintext= s.nextLine();

        System.out.println("enter the shift value: ");
        int shift =s.nextInt();

        String ciphertext = encrypt(plaintext, shift);
        System.out.println("chipertext: "+ ciphertext);

        s.close();
    }
    
    public static String encrypt(String text, int shift ){
        StringBuilder result= new StringBuilder();

        for(int i =0;i< text.length();i++){
          char c=text.charAt(i);

          if (Character.isLetter(c)){
            char base=Character.isLowerCase(c)? 'a' : 'A';
            c= (char ) ((c - base + shift ) % 26 + base);
          }
          result.append(c);
        }
        return result.toString();
    }
}
