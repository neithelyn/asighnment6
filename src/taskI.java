import java.util.Scanner;
public class taskI {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = "";
        for(int i =a.length()-1 ; i>=0; i--){
            char c = a.charAt(i);
            b+=c;
            if(a.equals(b)){
                System.out.println("Palindrome");
            }
        }
    }
}