public class insertion_sort_func {
    static void insertion_sort( int a[], int n){
        for( int i=1; i<n-1;i++){
            int current=a[i];
            int previous=i-1;
            while(previous>=0 && a[previous]>current){
                a[previous+1]=a[previous];
                previous--;
            }
            a[previous+1]=current;
        }
    }
    public static void main( String [] args){
        int [] arr={64,34,25,12,22,11,90};
        int n=arr.length;
        insertion_sort(arr,n);
        for(int i=0;i<n;i++){
                System.out.print(arr[i]+" ");
            }
        }

    }

