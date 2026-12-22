package Basic_Programs;

import java.util.Arrays;

public class AggressiveCows {

    static boolean canPlace(int[] s, int cows, int dist) {

        int count = 1;
        int last = s[0];

        for (int i = 1; i < s.length; i++) {

            if (s[i] - last >= dist) {

                count++;
                last = s[i];

                if (count == cows)
                    return true;
            }
        }

        return false;
    }

    public static int largestMinDist(int[] s, int cows) {

        Arrays.sort(s);

        int low = 1;
        int high = s[s.length - 1] - s[0];

        while (low < high) {

            int mid = (low + high + 1) / 2;

            if (canPlace(s, cows, mid))
                low = mid;
            else
                high = mid - 1;
        }

        return low;
    }

    public static void main(String[] args) {

        int[] s = {0, 3, 4, 7, 10, 9};
        int cows = 3;

        System.out.println(largestMinDist(s, cows));
        System.out.println(Arrays.toString(s));
        System.out.println(canPlace(s, cows, 3));
    }
}