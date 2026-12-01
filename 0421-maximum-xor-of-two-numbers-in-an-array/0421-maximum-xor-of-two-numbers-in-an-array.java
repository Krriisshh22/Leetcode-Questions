class Solution {
    static class Node{
        Node data[] = new Node[2];
        Node(){
            data[0] = data[1] = null;
        }
    }
    public static Node root;

    public static void insert(int n ){
        Node curr = root;
        for (int  i = 31; i>=0; i--){
            int bit = (n >> i) & 1;

            if (curr.data[bit] == null)
                curr.data[bit] = new Node();

            curr = curr.data[bit];
        }
    }
    public int getMax(int n){
        Node curr = root;
        int max = 0;
        for (int i=31; i>=0; i--){
            int bit = (n >> i) & 1;
            if (curr.data[1-bit] != null){
                max = max | (1 << i);
                curr = curr.data[1-bit];
            }
            else
                curr = curr.data[bit];
        }

        return max;
    }
    public int findMaximumXOR(int[] nums) {
        root = new Node();
        for (int i : nums){
            insert(i);
        }
        int max = 0;
        for (int i : nums){
            max = Math.max(max, getMax(i));
        }
        return max;

    }
}