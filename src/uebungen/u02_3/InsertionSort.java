package uebungen.u02_3;

public class InsertionSort {

    public void sortStrings(String[] a) {
        for (int king = 1; king < a.length; king++) {
            int jack = king;
            String temp = a[jack];

            while (jack > 0 && a[jack - 1].compareTo(temp) > 0) {
                a[jack] = a[jack - 1];
                jack--;
            }
            a[jack] = temp;
        }
    }
}