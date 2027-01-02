// 278. First Bad Version
// https://leetcode.com/problems/first-bad-version/
// Easy | Java | Accepted 2027-01-01
// Runtime 14 ms | Memory 41.8 MB

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1;
        int r = n;
        int ans = 0;
        while(l<=r)
        {
            int mid = l + (r-l)/2;
            if(isBadVersion(mid))
            {
                ans = mid;
                r = mid-1;
            }
            else
            {
                l = mid+1;
            }
            
        }
        return ans;
    }
}
