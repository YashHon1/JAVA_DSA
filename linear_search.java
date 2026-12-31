public class linear_search {
    public static void main(String [] args){
        int [] arr={10,20,30,40,50};
        int n=arr.length;
        int x=30;
        boolean found=false;

        for(int i=0;i<n;i++){
            if(arr[i]==x){
                found=true;
                break;
            }
        }

        if(found){
            System.out.println(x+" is present in the array.");
        } else {
            System.out.println(x+" is not present in the array.");
        }
    }
}
