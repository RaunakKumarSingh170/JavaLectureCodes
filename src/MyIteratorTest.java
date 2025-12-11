import java.util.ArrayList;
import java.util.Iterator;

public class MyIteratorTest {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(6);
        list.add(6);
        list.add(6);

        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            int value = it.next();
            System.out.println(value);

            if (value == 6) {
                it.remove();
            }
        }

        System.out.println(list); // remaining elements
    }
}
