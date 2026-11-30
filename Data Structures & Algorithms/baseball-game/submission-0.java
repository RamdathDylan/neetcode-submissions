class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> stack = new ArrayDeque<>();
        int res = 0;
        for (String op : operations) {
            switch (op) {
                case "+": {
                    int top = stack.pop();
                    int newTop = top + stack.peek();
                    stack.push(top);
                    stack.push(newTop);
                    res += newTop;
                    break;
                }
                case "D": {
                    int doubled = 2 * stack.peek();
                    stack.push(doubled);
                    res += doubled;
                    break;
                }
                case "C":
                    res -= stack.pop();
                    break;
                default: {
                    int val = Integer.parseInt(op);
                    stack.push(val);
                    res += val;
                }
            }
        }
        return res;
    }
}