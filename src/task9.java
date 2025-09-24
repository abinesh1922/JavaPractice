public class task9 {
    public static void main(String[] args) {
        int arr[][] = {{1,8,2}, {4,6,5}, {9,5,8}};
        int max = arr[0][0];
        for(int i=0; i<arr.length; i++) {
            for(int j=0; j<arr[i].length; j++) {
                if(max<arr[i][j]){
                    max = arr[i][j];
                }
            }
        }
        System.out.println(max);
    }
}
