class Solution {
    public int maxDepth(String s) {
        Stack <Character> st= new Stack <>();
        int max=0,count=0;
        for (char c: s.toCharArray()){
            if (st.isEmpty() && c=='(') {
                st.push(c);
                count++;
                max=count;
            }
            else {
                if (c=='(') {
                    st.push(c);
                    count++;
                }
                if (c==')') count--;
            }
            max=Math.max(max,count);
        }
        return max;
    }
}