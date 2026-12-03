import java.util.List;

public class InsertionSort implements Sorting<Integer> {
    @Override
    public void sort(List<Integer> nums) {
        for (int i = 1;i < nums.size(); i++){ //i = 0 уже отсортирован так что с 1 начинаем
            int key = nums.get(i); //запоминаем значение элемента
            int j = i - 1; //ставим указатель j слева от текущего
            while (j >= 0 && nums.get(j).compareTo(key) > 0){ //пока не дошли до конца списка и элемент больше текущего чсила
                nums.set(j + 1, nums.get(j)); //двигаем больший элемент вправо для вставки
                j--; //двигаем указатель влево
            }
            nums.set(j + 1, key);// вставляем key справа от j
        }

    }
}