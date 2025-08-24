import java.util.Scanner;
public class mergeSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter the elements of the array");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(reversePairs(nums));
    }
    public static int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }
    public static int mergeSort(int[] nums, int left, int right) {
        if (left >= right){
            return 0;
        } 
        int mid = left + (right - left) / 2;
        int count = mergeSort(nums, left, mid) + mergeSort(nums, mid + 1, right);
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            if (nums[i] >= 2 * nums[j]) {
                temp[k++] = nums[i];
                i++;
            }else{
                temp[k++] = nums[j];
                count += mid - i + 1;
                j++;
            }
        }
        while (i <= mid) {
            temp[k++] = nums[i++];
        }
        while (j <= right) {
            temp[k++] = nums[j++];
        }
        for (int p = 0; p < temp.length; p++) {
            nums[left + p] = temp[p];
        }
        return count;
    }
    public static int countReversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }
}