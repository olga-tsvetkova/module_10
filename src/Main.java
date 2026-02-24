import java.util.ArrayList;
import java.util.List;

public class Main {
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