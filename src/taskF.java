import java.util.Scanner;
public class taskF {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = "";
        for(int i = 0; i<a.length(); i++){
            char c = a.charAt(i);
            if (!Character.isDigit(c)){
                b+=c;
            }
        }
        System.out.println(b);
    }
}