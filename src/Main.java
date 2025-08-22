import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3, 3, 3, 3};

        System.out.println("Исходный массив: " + Arrays.toString(nums));

        int[] result = removeDuplicates(nums);

        System.out.println("Результат без дубликатов: " + Arrays.toString(result));
    }

    /**
     * Удаляет дубликаты из отсортированного массива с помощью алгоритма two-pointers.
     * Возвращает новый массив без дубликатов.
     */
    public static int[] removeDuplicates(int[] nums) {
        if (nums.length == 0) return new int[0];

        int writeIndex = 1; // указывает, куда писать следующий уникальный элемент

        for (int readIndex = 1; readIndex < nums.length; readIndex++) {
            if (nums[readIndex] != nums[readIndex - 1]) {
                nums[writeIndex] = nums[readIndex];
                writeIndex++;
            }
        }

        return Arrays.copyOf(nums, writeIndex);
    }
}
