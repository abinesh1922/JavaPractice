public class insertionSort {
    public static void main (String[] args){
        System.out.println("before Sorting");
        int[] nums = {3,4,7,2,1,6};
        int size = nums.length;
        for(int num:nums){
            System.out.print(num + " ");
        }

        for(int i=1; i<size; i++)
        {
            int key = nums[i];
            int j = i-1;
            while(j>=0 && nums[j] > key)
            {
                nums[j+1] = nums[j];
                j--;
            }
            nums[j+1] = key;
        }
        System.out.println("\nAfter Sorting");
        for(int num:nums){
            System.out.print(num + " ");
        }
    }
}
