public class MaxConsecutivelyRepeatedElement {
    public static void main(String[] args) {
        int[] arr = {3, 1, 6, 6, 1, 0};
        findmaxconse(arr);
    }
    public static void findmaxconse(int[] arr){
        int count=1;
        int maxi=0;
        int element=Integer.MIN_VALUE;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
                count++;
            }
            else
               count=1;
            if(count>maxi){
                maxi=count;
                element =arr[i];
            }
        }
        System.out.println("element is "+element+" repeated  for "+maxi+"times");
    }
}
