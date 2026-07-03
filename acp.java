import java.util.ArrayList;

public class acp {
    private ArrayList<Integer> digitList;

    public acp(int num) {
        digitList = new ArrayList<Integer>();

        if (num == 0) {
            digitList.add(0);
        }

        while (num > 0) {
            digitList.add(0, num % 10);
            num /= 10;
        }
    }
}