public class bubble_sort {
    public static void main (String [] args){
        int []arr = {64, 34, 25, 12, 22, 11, 90};
        int n = arr.length;

        for( int i=0 ;i<n-1;i++){
            for(int j=1;j<n-i;j++){
                if(arr[j-1]>arr[j]){
                    int temp=arr[j-1];
                    arr[j-1]=arr[j];
                    arr[j]=temp;
                }
            }
        }

        System.out.println("Sorted array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
