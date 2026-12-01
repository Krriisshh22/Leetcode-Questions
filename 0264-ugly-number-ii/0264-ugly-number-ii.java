class Solution {
    public int nthUglyNumber(int n) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        int n2 = 2;
        int n3 = 3;
        int n5 = 5;
        int i2 = 0;
        int i3 = 0;
        int i5 = 0;
        while (list.size() <= n){
            int min = Math.min(Math.min(n2, n3), n5);
            list.add(min);
            if (min == n2){
                i2++;
                n2 = list.get(i2)*2;
            }
            if (min == n3){
                i3++;
                n3 = list.get(i3)*3;
            }
            if (min == n5){
                i5++;
                n5 = list.get(i5)*5;
            }
        }
        return list.get(n-1);
    }
}