import java.util.Stack;

public class PrefixEvaluation 
{
    public static int evaluatePrefix(String expression) 
    {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (int i = tokens.length - 1; i >= 0; i--) 
        {
            String token = tokens[i];
            if (isNumber(token)) 
            {
                stack.push(Integer.parseInt(token));
            } 
            else 
            {
                int left = stack.pop();
                int right = stack.pop();
                int result = 0;

                switch (token) 
                {
                    case "+":
                        result = left + right;
                        break;
                    case "-":
                        result = left - right;
                        break;
                    case "*":
                        result = left * right;
                        break;
                    case "/":
                        result = left / right;
                        break;
                    case "^":
                        result = (int) Math.pow(left, right);
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid operator: " + token);
                }
                stack.push(result);
            }
        }
        return stack.pop();
    }

    private static boolean isNumber(String token)
    {
        if (token == null || token.isEmpty()) return false;
        if (token.startsWith("-")) 
        {
            return token.length() > 1 && token.substring(1).matches("\\d+");
        }
        return token.matches("\\d+");
    }

    public static void main(String[] args) 
    {
        String expression = "+ 12 * 3 4";
        System.out.println("Prefix Evaluation Result: " + evaluatePrefix(expression));
    }
}