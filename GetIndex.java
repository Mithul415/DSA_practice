class Solution { 
    public int getIndex(ArrayReader reader) 
    { 
        int lo = 0; int hi = reader.length() - 1;

        while (lo < hi) {
            int mid = (lo + hi) / 2;

            int left  = hi - mid;
            int right = mid - lo;

            int extra = (left > right) ? 1 : 0;

            int cmp = reader.compareSub(lo, lo + right - 1, mid + 1, hi - extra);

            if (cmp == 0) {
                return hi - extra + 1;
            } else if (cmp == 1) {
                hi = lo + right - 1;
            } else {
                lo = mid + 1;
                hi = hi - extra;
            }
        }

        return lo;
    }
}