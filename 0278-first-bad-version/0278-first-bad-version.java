/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        

        // Binary Type - 1;
        //1 2 3 4 5 6 7
        //1 2 3 4 5 6 7
        //F F F F T T T
        //l
        //            h
        //      m
        

        int low = 1;
        int high = n;

        while(low < high){
            int mid = low + (high - low) / 2;

            if(isBadVersion(mid)){
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}