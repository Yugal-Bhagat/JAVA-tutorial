public class MargeSort {
    public static void conquer(int arr[], int si, int mid,int ei){
        int[] marge = new int[ei-si+1];
        int idx1 = si;
        int idx2 = mid+1;
        int x = 0;
        while(idx1 <= mid && idx2 <= ei ){
            if(arr[idx1] <= arr[idx2]){
                marge[x] = arr[idx1];
                x++;
                idx1++;
            }
            else{
                marge[x] = arr[idx2];
                x++;
                idx2++;
            }  
        }
        while(idx1 <= mid ){
            marge[x] = arr[idx1];
            x++;
            idx1++;
        }
        while(idx2 <= ei ){
            marge[x] = arr[idx2];
            x++;
            idx2++;
        }
        for(int i=0, j=si; i<marge.length; i++, j++ ){
            arr[j] = marge[i];
        }
    }
    public static void divide(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;
        divide(arr, si, mid);
        divide(arr, mid + 1, ei);
        conquer(arr ,si, mid, ei);
    }
    public static void main(String[] args) {
        int[] arr = { 5, 3, 6, 8, 2, 9 };
        int n = arr.length;
        divide(arr, 0, n-1);
        System.out.print(" The sorted array is : ");
        for (int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
