package uebungen;

public class u02 {
    // 2-1 InsertionSort Backwards
    public static void insertionSortBackwards(int[] a) {
        for (int king = a.length - 2; king >= 0; king--) {
            int jack = king;
            int temp = a[jack];

            while (jack < a.length - 1 && a[jack + 1] < temp) {
                a[jack] = a[jack + 1];
                jack++;
            }
            a[jack] = temp;
        }
    }

    // 2-2 Median
    public static double findMedian(int[] a) {
        for (int king = a.length - 2; king >= 0; king--) {
            int jack = king;
            int temp = a[jack];

            while (jack < a.length - 1 && a[jack + 1] < temp) {
                a[jack] = a[jack + 1];
                jack++;
            }
            a[jack] = temp;
        }
        double median = 0;

        // if array is even:
        if (a.length % 2 == 0) {
           return  median = (a[a.length / 2] + a[a.length / 2 - 1]) / 2.0;
           // if array is odd
        } else {
          return   median = a[(a.length - 1) / 2] ;
        }
    }
}

