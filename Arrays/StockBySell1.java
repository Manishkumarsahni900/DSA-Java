public class StockBySell1 {
    public static int stockBuySell(int[] arr, int n) {
        int min = Integer.MAX_VALUE;
        int maxP = 0;

        for (int price : arr) {
            if (price < min) {
                min = price;
            }
            maxP = Math.max(maxP, price - min);
        }

        return maxP;
    }

    public static void main(String[] args) {
        int arr[] = {7, 1, 5, 3, 6, 4};
        int n = arr.length;

        System.out.println(stockBuySell(arr, n));
    }
}
