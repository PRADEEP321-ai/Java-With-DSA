class Solution {

    public int firstOccurance(int[] arr,int target){
        int l = 0;
        int h = arr.length - 1;

        int ans = -1;

        while(l <= h){
            int mid = l + (h - l) / 2;
            if(arr[mid] == target){
                ans = mid;
                h = mid - 1;
            } else if(arr[mid] < target){
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }

        return ans;
    }

    public int secondOccurance(int[] arr,int target){
        int l = 0;
        int h = arr.length - 1;

        int ans = -1;

        while(l <= h){
            int mid = l + (h - l) / 2;
            if(arr[mid] == target){
                ans = mid;
                l = mid + 1;
            } else if(arr[mid] < target){
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }

        return ans;
    }
    public int[] searchRange(int[] nums, int target) {

        int firstIdx = firstOccurance(nums, target);
        int sencondIdx = secondOccurance(nums, target);

        int[] arr = new int[2];
        arr[0] = firstIdx;
        arr[1] = sencondIdx;

        return arr;
        
    }
}