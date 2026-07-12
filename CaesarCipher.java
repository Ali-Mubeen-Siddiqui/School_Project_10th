/*CaesarCipher.java*/
import java.util.Scanner;

public class CaesarCipher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\tMESSAGE ENCRYPTOR");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter the message: ");
        String msg = sc.nextLine();

        System.out.print("Enter shift value: ");
        int shift = sc.nextInt();

        String result = "";

        for (int i = 0; i < msg.length(); i++) {
            char ch = msg.charAt(i);

            if (choice == 1) {

                if (ch >= 'A' && ch <= 'Z')
                    ch = (char)(((ch - 'A' + shift) % 26) + 'A');

                else if (ch >= 'a' && ch <= 'z')
                    ch = (char)(((ch - 'a' + shift) % 26) + 'a');

            }

            else if (choice == 2) {

                if (ch >= 'A' && ch <= 'Z')
                    ch = (char)(((ch - 'A' - shift + 26) % 26) + 'A');

                else if (ch >= 'a' && ch <= 'z')
                    ch = (char)(((ch - 'a' - shift + 26) % 26) + 'a');

            }

            result += ch;
        }

        if (choice == 1){
            System.out.println("Encrypted Message : " + result);
        }
        else if (choice == 2){
            System.out.println("Decrypted Message : " + result);
        }
        else{
            System.out.println("Invalid Choice!");
        }
        sc.close();
    }
}