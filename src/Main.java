import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void bubbleSort(ArrayList<Integer> intList) {
        for (int i = 0; i < intList.size() - 1; i++) {
            for (int j = 0; j < intList.size() - i - 1; j++) {
                if (intList.get(j) > intList.get(j + 1)) {
                    int temp = intList.get(j);
                    intList.set(j, intList.get(j + 1));
                    intList.set(j + 1, temp);
                }
            }
        }
    }

    public static void bubbleSort(int[] intArray) {
        // Реализовать сортировку для массива
        for (int i = 0; i < intArray.length - 1; i++) {
            for (int j = 0; j < intArray.length - i - 1; j++) {
                if (intArray[j] > intArray[j + 1]) {
                    int temp = intArray[j];
                    intArray[j] = intArray[j + 1];
                    intArray[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int N =100;
        int buf = 0;

        List<Integer> list = new ArrayList<>();
        // заполняем список числами от 1 до N
        for (int i = 1; i <=N; i++) {
            list.add(i);
        }

        // попарно меняем элементы
        for (int i = 0; i < N; i++) {
            if (i%2==1){
                list.remove(i-1);
                list.add(i,buf);
            }else{
                buf = list.get(i);
            }
        }
        // вывод результата
        System.out.println("Результат: ");
        for (int i = 0; i <N; i++) {
            System.out.println("i [ " +i+ " ] = " +list.get(i));
        }

    }
}