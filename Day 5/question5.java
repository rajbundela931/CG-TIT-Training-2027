public class question5 {
    public static int findBestStreak(int[] profits) {
        int currentStreak = profits[0];
        int bestStreak = profits[0];

        for (int i = 1; i < profits.length; i++) {
            // 1. Extend running streak or restart from the current day
            currentStreak = Math.max(profits[i], currentStreak + profits[i]);

            // 2. Save the highest streak total seen so far
            bestStreak = Math.max(bestStreak, currentStreak);
        }

        return bestStreak;
    }

    public static void main(String[] args) {
        int[] profits = {-2, 1, -3, 4, -1, 2, 1, -5};
        int bestTotal = findBestStreak(profits);
        System.out.println("Best Unbroken Streak Total: " + bestTotal);
    }
}