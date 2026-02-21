import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
         Scanner sc = new Scanner(System.in);
        while(true){
            System.out.print("$ ");
            String command = sc.nextLine();

            if(command.equals("echo ")){
                System.out.println(sc.next());
            }
        }
    }
}
