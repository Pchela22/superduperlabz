import java.util.List;
import java.util.ArrayList;

public class MergeSort implements Sorting<Integer> {
    private void slice(List<Integer> nums, int start, int end) {
        if (start >= end){ // проверяем что массив не состоит из одного элемента
            return;
        }
        int middle = start + (end - start) / 2; //середина

        slice(nums, start, middle); //сортируем левую полвоину

        slice(nums, middle + 1, end); //слортируем правую половину

        merge(nums, start, middle, end); //сливаем две половины
    }

    private void merge(List<Integer> nums, int start, int middle, int end) {
        List<Integer> left = new ArrayList<>(nums.subList(start, middle + 1)); //временный список для левой части
        List<Integer> right = new ArrayList<>(nums.subList(middle + 1, end + 1)); //для правой

        int i = 0, j = 0;
        int k = start;

        while (i < left.size() && j < right.size()) { //сравниваем и сливаем элементы
            if (left.get(i) <= right.get(j)) {
                nums.set(k, left.get(i));
                i++;
            } else {
                nums.set(k, right.get(j));
                j++;
            }
            k++;
        }
        while (i < left.size()) { //добавляем остатки с левой части
            nums.set(k, left.get(i));
            i++;
            k++;
        }
        while (j < right.size()) { //добавляем остатки с правой чсти
            nums.set(k, right.get(j));
            j++;
            k++;
        }
    }

    @Override
    public void sort(List<Integer> nums) {
        slice(nums, 0, nums.size() - 1);
    }
}
