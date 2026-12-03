public class lab1_2 {
    public int removeElementInplace(int[] arr, int val) {
        int k = 0; //указатель для записи крутых классных элементов
        for (int i = 0;i < arr.length; i++){
            if (arr[i] != val){ //если элемент не равен val оставляем его
                arr[k] = arr[i]; //записываем элемент на позицию k
                k++;
            }
        }
        return k;
    }
//    void main(){
//        System.out.println(removeElementInplace(new int[]{6,6,6,6,1}, 6));
//    }
}