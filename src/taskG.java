import java.util.Scanner;
public class taskG {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = a.replace(" ", "_");
        System.out.println(b);
    }
}