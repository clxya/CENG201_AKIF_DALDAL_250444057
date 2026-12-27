package ds;

import java.util.Comparator;
import model.Order;

public class OrderSorter {

    //guard check preventing null crashs
    public static void mergeSort(Order[] arr, Comparator<Order> comp) {
        if (arr == null || arr.length < 2 || comp == null) {
            return;
        }
        divide(arr, 0, arr.length - 1, comp);
    }

    private static void divide(Order[] arr, int l, int r, Comparator<Order> comp) {
        if (l >= r) {
            return;
        }

        int m = (l + r) / 2;
        divide(arr, l, m, comp);
        divide(arr, m + 1, r, comp);
        combine(arr, l, m, r, comp);
    }

    private static void combine(Order[] arr, int l, int m, int r, Comparator<Order> comp) {
        int leftSize = m - l + 1;
        int rightSize = r - m;

        Order[] L = new Order[leftSize];
        Order[] R = new Order[rightSize];

        for (int a = 0; a < leftSize; a++) {
            L[a] = arr[l + a];
        }
        for (int b = 0; b < rightSize; b++) {
            R[b] = arr[m + 1 + b];
        }

        int a = 0, b = 0;
        int idx = l;

        // if same appears choose the left so line goes straight
        while (a < leftSize && b < rightSize) {
            if (comp.compare(L[a], R[b]) <= 0) {
                arr[idx] = L[a];
                a++;
            } else {
                arr[idx] = R[b];
                b++;
            }
            idx++;
        }

        //moving rest to left
        while (a < leftSize) {
            arr[idx++] = L[a++];
        }

        while (b < rightSize) {
            arr[idx++] = R[b++];
        }
    }
}