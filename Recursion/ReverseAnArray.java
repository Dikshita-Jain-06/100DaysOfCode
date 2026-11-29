class Solution {
    
    public void reverseArray(int arr[]) {
        // code here
        swap(arr,0,arr.length-1);
        
    }
    public void swap(int arr[], int left, int right){
        int n = arr.length;
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
