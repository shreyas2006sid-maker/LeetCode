class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            switch (token) {
                case "+": {
                    stack.push(stack.pop() + stack.pop());
                    break;
                }
                case "-": {
                    int n1 = stack.pop(); // right operand (b)
                    int n2 = stack.pop(); // left operand (a)
                    stack.push(n2 - n1);
                    break;
                }
                case "*": {
                    stack.push(stack.pop() * stack.pop());
                    break;
                }
                case "/": {
                    int n1 = stack.pop(); // divisor (b)
                    int n2 = stack.pop(); // dividend (a)
                    stack.push(n2 / n1);
                    break;
                }
                default: {
                    stack.push(Integer.parseInt(token));
                    break;
                }
            }
        }
        return stack.pop();
    }
}