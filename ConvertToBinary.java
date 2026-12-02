import java.util.Scanner;

/**
 * Converts a Stack<E> object into binary.
 *
 * @author Kristen Stuart
 * @version Fall 2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        boolean flag = false;
        
        while(!flag){
            System.out.print("Enter an integer in [0, 2147483647] or done to end: ");
            String input = in.nextLine();

            if(input.equals("done")){
                flag = true;
            } else {
                int num = Integer.parseInt(input);

                Stack<Integer> stack = new Stack<Integer>();
                while(num / 2 != 0){
                    stack.push(num % 2);
                    num = num - ((num/2) + (num%2));
                }
                stack.push(1);

                System.out.println("The equivalent binary number is: " + stack.toString());
                System.out.print("Press Enter to continue");
                in.nextLine();
                
                System.out.print('\u000C');
            }
        }
    }
}