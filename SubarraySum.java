
class SubarraySum {
    public static void main(String[] args) {

        int a[] = {1, 2, 3, 7, 5};
        int target = 12;

        for (int i = 0; i < a.length; i++) {
            int sum = 0;

            for (int j = i; j < a.length; j++) {
                sum += a[j];

                if (sum == target) {
                    for (int k = i; k <= j; k++) {
                        System.out.print(a[k] + " ");
                    }
                    return;
                }

                if (sum > target)
                    break;
            }
        }

        System.out.println("No subarray found");
    }
}
