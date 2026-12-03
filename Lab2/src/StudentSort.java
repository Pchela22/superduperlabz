import java.util.List;
import java.util.ArrayList;

public class StudentSort implements Sorting<Student> {
    @Override
    public void sort(List<Student> students) {
        mergeSort(students, 0, students.size() - 1, true); // сортируем по возрасту

        mergeSort(students, 0, students.size() - 1, false); //сортируем по имени
    }

    private void mergeSort(List<Student> list, int start, int end, boolean sortByAge) {
        if (start >= end) {
            return;
        }
        int middle = start + (end - start) / 2;
        mergeSort(list, start, middle, sortByAge);
        mergeSort(list, middle + 1, end, sortByAge);
        merge(list, start, middle, end, sortByAge);
    }

    private void merge(List<Student> list, int start, int middle, int end, boolean sortByAge) {
        List<Student> left = new ArrayList<>(list.subList(start, middle + 1));
        List<Student> right = new ArrayList<>(list.subList(middle + 1, end + 1));

        int i = 0, j = 0;
        int k = start;

        while (i < left.size() && j < right.size()) {
            boolean isLessOrEqual;

            if (sortByAge) {
                isLessOrEqual = left.get(i).getAge() <= right.get(j).getAge();
            } else {
                isLessOrEqual = left.get(i).getName().compareTo(right.get(j).getName()) <= 0;
            }

            if (isLessOrEqual) {
                list.set(k, left.get(i));
                i++;
            } else {
                list.set(k, right.get(j));
                j++;
            }
            k++;
        }

        while (i < left.size()) {
            list.set(k, left.get(i));
            i++;
            k++;
        }

        while (j < right.size()) {
            list.set(k, right.get(j));
            j++;
            k++;
        }
    }
}