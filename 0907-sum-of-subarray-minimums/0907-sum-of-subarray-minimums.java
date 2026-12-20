class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int nS[] = new int[n];
        int pS[] = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i<n; i++){
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            if (st.isEmpty())
                pS[i] = -1;

            else
                pS[i] = st.peek();

            st.push(i);
        }

        st.clear();

        for (int j = n-1; j>=0; j--){
            while (!st.isEmpty() && arr[st.peek()] > arr[j]){
                st.pop();
            }
            if (st.isEmpty())
                nS[j] = n;
            else
                nS[j] = st.peek();

            st.push(j);
        }

        long sum = 0;
        for (int k = 0; k<n; k++){
            sum += (long)arr[k]*(k-pS[k])*(nS[k]-k);
        }
        long mod = 1000000007L;
        return (int)(sum%mod);
    }
}