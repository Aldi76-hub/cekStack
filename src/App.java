import java.util.Scanner;
import java.util.Stack;
public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");
        Scanner input = new Scanner(System.in);

        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();

        System.out.print("Masukkan jumlah Stack 1 :");
        int s1 = input.nextInt();
        System.out.println("Masukkan nilai Stack 1 :");
        for(int a = 1; a <= s1; a++){
            System.out.print("ke "+a+" :");
            stack1.push(input.nextInt());
        }

        System.out.print("Masukkan jumlah Stack 2 :");
        int s2 = input.nextInt();
        System.out.println("Masukkan nilai Stack 2 :");
        for(int b = 1; b <= s2; b++){
            System.out.print("ke "+b+" :");
            stack2.push(input.nextInt());
        }

        // System.out.println(stack1.size()+"  "+stack2.size());

        if(stack1.size() == stack2.size()){
            // System.out.println("sama"+stack1+" "+stack2);
            for(int c = 1; c <= stack1.size() ; c++){
                if(!stack1.get(c).equals(stack2.get(c))){
                    System.out.println("Nilai stack tidak sama");
                    System.out.println("Pada Nilai ke "+c+"\t Stack1 : "+stack1.get(c)+", Stack2 : "+stack2.get(c));
                }else{
                    System.out.println("Jumlah dan nilai kedua stack sama");
                }
            }
        }else{
            System.out.println("Jumlah stack tidak sama");
            System.out.println("Stack 1 : "+stack1.size()+" Nilai");
            System.out.println("Stack 2 : "+stack2.size()+" Nilai");
        }
    }
}
