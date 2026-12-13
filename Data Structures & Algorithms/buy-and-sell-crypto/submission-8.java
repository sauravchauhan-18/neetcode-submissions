class Solution {
    public int maxProfit(int[] a) {
        int min=a[0],p=0;

        for(int i=1;i<a.length;i++){
        p = Math.max(p,a[i]-min);
        min = Math.min(min,a[i]);
        }
        return p;
    }
}
