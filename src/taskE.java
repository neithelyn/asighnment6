import java.util.Scanner;
public class taskE {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            if (a.indexOf(c) == a.lastIndexOf(c)) {
                System.out.println(c);
                break;
            }
        }
    }
}