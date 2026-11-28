import java.util.Scanner;
public class taskK {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        char[] b = a.toCharArray();
        for (int i = 0; i < b.length; i++) {
            if (i==0 || b[i-1] == ' ') {
                b[i] = Character.toUpperCase(b[i]);
            }
        }
        System.out.println(b);
    }
}