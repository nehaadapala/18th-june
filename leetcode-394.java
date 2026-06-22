class Solution {
    public String decodeString(String s) {
        Stack<String> stack = new Stack<>();
        int i = 0;

        while (i < s.length()) {

            // If digit → build full number
            if (Character.isDigit(s.charAt(i))) {
                String num = "";
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num += s.charAt(i);
                    i++;
                }
                stack.push(num);
            }

            // If '[' → skip
            else if (s.charAt(i) == '[') {
                i++;
            }

            // If ']' → decode
            else if (s.charAt(i) == ']') {
                String str = "";

                // Build string
                while(!stack.peek().matches("\\d+")){
                    str = stack.pop() + str;
                }

                // Get number
                int count = Integer.parseInt(stack.pop());

                // Repeat string
                StringBuilder repeated = new StringBuilder();
                for (int k = 0; k < count; k++) {
                    repeated.append(str);
                }

                // Push back
                stack.push(repeated.toString());
                i++;
            }

            // Normal character
            else {
                stack.push(String.valueOf(s.charAt(i)));
                i++;
            }
        }

        // Final result
        String result = "";
        while (!stack.isEmpty()) {
            result = stack.pop() + result;
        }

        return result;
    }
}