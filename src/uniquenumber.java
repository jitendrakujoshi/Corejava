import java.util.ArrayList;

public class uniquenumber {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(2);
        list.add(4);
        list.add(1);
        list.add(5);
        list.add(6);
        list.add(9);
        list.add(10);


        for (int i = 0; i < list.size(); i++) {

            int num = list.get(i);

            if (list.indexOf(num) == list.lastIndexOf(num)) {
                System.out.println(num);
            }
        }
    }
}
