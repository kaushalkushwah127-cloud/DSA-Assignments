class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for (String c : operations){
            if (!c.equals("C") && !c.equals("D") && !c.equals("+")) st.push(Integer.parseInt(c));
            else if(c.equals("C")) st.pop();
            else if(c.equals("D")) st.push(2*st.peek());
            else if(c.equals("+")){
                int  =st.pop();
                int temp1=st.peek();
                st.push(temp);
                st.push(temp+temp1);
            }
        }
        int sum=0;
        while (!st.isEmpty()) {
            sum+=st.pop();
        }
        return sum;
    }
}