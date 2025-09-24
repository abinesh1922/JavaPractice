public class bubbleSort {
    public static void main(String[] args) {
        int[] nums = {8, 4, 2, 5, 6, 2, 1};
        int size = nums.length;
        int temp;

        System.out.println("Before Sorting");
        for(int num:nums){
            System.out.print(num + " ");
        }
        System.out.println("\nSorting Process:");
        for (int i = 0; i < size; i++)
        {
            for (int j = 0; j < size-1-i; j++)
            {
                if (nums[j] > nums[j + 1])
                {
                    temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
            for (int num:nums){
                System.out.print(num + " ");
            }
            System.out.println();
        }
        System.out.println("\nAfter sorting");
        for(int num:nums){
            System.out.print(num + " ");
        }
    }
}