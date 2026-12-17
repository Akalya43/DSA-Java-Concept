//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)

import java.util.Arrays;

public class BubbleSort {
    public BubbleSort() {
    }

    static void bubblesort(int[] a) {
        boolean swap = false;

        for(int i = 0; i < a.length; ++i) {
            for(int j = 1; j <= a.length - i - 1; ++j) {
                if (a[j - 1] > a[j]) {
                    int temp = a[j - 1];
                    a[j - 1] = a[j];
                    a[j] = temp;
                    swap = true;
                }
            }

            if (!swap) {
                break;
            }
        }

        System.out.println(Arrays.toString(a));
    }

    public static void main(String[] args) {
        int[] arr = {14, 12, 5, 9, 2, 10};
        bubblesort(arr);
    }
}
