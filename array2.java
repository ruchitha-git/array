public class array2 {
    public static void main(String[]args){
        int array[]={3,6,5,9,8,2,1};
        int sum=0;
        for(int i=0;i<array.length;i++){
            sum=sum+array[i];
        }
        int avg= sum/array.length;
        System.out.println("sum"+" "+sum);
        System.out.println("avg"+" "+avg);
    }
}
