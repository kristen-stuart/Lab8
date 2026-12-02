import java.util.Scanner;

/**
 * Implements postfix notation calculation using a Stack<E> object.
 *
 * @author Kristen Stuart
 * @version Fall 2026
 */
public class PostFixCalculator
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        boolean flag = false;

        while(!flag){
            System.out.print("Enter a postfix expression or DONE to end: ");
            String input = in.nextLine();
            System.out.println();
            String[] values = input.split(" ");

            if(input.equals("DONE")){
                flag = true;
            } else {
                Stack<Double> stack = new Stack<Double>();

                for(int i = 0; i < values.length; i++){
                    if(values[i].equals("+") || values[i].equals("-") || values[i].equals("*") || values[i].equals("/")){
                        if(values[i].equals("+")){
                            double num1 = stack.pop();
                            double num2 = stack.pop();
                            stack.push(num2 + num1);
                        }
                        if(values[i].equals("-")){
                            double num1 = stack.pop();
                            double num2 = stack.pop();
                            stack.push(num2 - num1);
                        }
                        if(values[i].equals("*")){
                            double num1 = stack.pop();
                            double num2 = stack.pop();
                            stack.push(num2 * num1);
                        }
                        if(values[i].equals("/")){
                            double num1 = stack.pop();
                            double num2 = stack.pop();
                            stack.push(num2 / num1);
                        }
                    } else {
                        stack.push(Double.parseDouble(values[i]));
                    }
                }
                double result = stack.pop();
                
                System.out.println("The expression " + input + " evaluates to " + result);
                System.out.println();
                System.out.print("Press Enter to continue");
                in.nextLine();
                
                System.out.print('\f');
            }
        }
    }
}