public class Count_Even {
    public static void main(String[] args) {
        int[] arr = {12,13,34,5,67};

        int count = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i] % 2 == 0){
                count++;
            }
        }
        System.out.println("There are "+count+" Even Numbers");
    }
}
