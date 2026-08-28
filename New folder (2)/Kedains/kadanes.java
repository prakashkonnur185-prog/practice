public class kadanes {
    public static int kadane(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int maxsum = arr[0];
        int currentsum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentsum = Math.max(arr[i], currentsum + arr[i]);
            maxsum = Math.max(maxsum, currentsum);
        }
        return maxsum;
    }

    public static void main(String[] args) {
        System.out.println(kadane(new int[] {-2,3,-1,4,-5}));
    }
}
