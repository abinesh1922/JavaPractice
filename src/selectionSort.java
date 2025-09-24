public class selectionSort {
    public static void main(String[] args){
        int nums[] = {3,5,6,2,4,1};
        int size = nums.length;
        int temp;
        int minIndex;
        System.out.println("Before Sorting");
        for (int num:nums){
            System.out.print(num + " ");
        }
        System.out.println("\nSortingProcess");
        for(int i=0;i<size-1;i++)
        {
            minIndex = i;
            for(int j=i+1;j<size;j++)
            {
                if(nums[minIndex]>nums[j]){
                    minIndex = j;
                }
            }
            temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;

            for (int num:nums){
                System.out.print(num + " ");
            }
            System.out.println();
        }
        System.out.println("\nAfter Sorting");
        for (int num:nums){
            System.out.print(num + " ");
        }
    }
}
