public class Jan_01 {

    static int firstBad = 6;

    public static boolean isBadVersion(int version) {
        return version >= firstBad;
    }

    public static int firstBadVersion(int n) {

        int low = 1;
        int high = n;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (isBadVersion(mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        int n = 10;

        int result = firstBadVersion(n);

        System.out.println("Total Versions: " + n);
        System.out.println("First Bad Version: " + result);
    }
}
