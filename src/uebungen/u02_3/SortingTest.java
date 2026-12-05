package uebungen.u02_3;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class SortingTest {
    private String[] getNames() throws IOException {
        String fileName = "/Users/ayham/Desktop/names.txt";

        FileInputStream fis = new FileInputStream(fileName);
        String text = new Scanner(fis).useDelimiter("\\A").next();
        String[] names = text.split(" ");
        return names;
    }

    private void testSortStrings(String[] a) {
        System.out.println("Original String array");
        System.out.println(Arrays.toString(a));

        InsertionSort sort = new InsertionSort();
        sort.sortStrings(a);

        System.out.println("Sorted String array");
        System.out.println(Arrays.toString(a));

        System.out.println("The 938th name is " + a[937]);
    }

    public static void main(String[] args) throws IOException {
        SortingTest sortingTest = new SortingTest();
        String[] a = sortingTest.getNames();
        sortingTest.testSortStrings(a);
    }
}
