class Solution {
    public boolean lemonadeChange(int[] bills) {
        int n = bills.length;
        int fiveCount = 0, tenCount = 0, twentyCount = 0;
        for (int i = 0; i < n; i++) {
            if (bills[i] == 5) {
                fiveCount++;
            } else if (bills[i] == 10) {
                tenCount++;
                if (fiveCount == 0)
                    return false;
                fiveCount--;
            } else {
                twentyCount++;
                if (tenCount > 0 && fiveCount > 0) {
                    tenCount--;
                    fiveCount--;
                } else if (fiveCount >= 3) {
                    fiveCount -= 3;
                } else {
                    return false;
                }

            }
        }
        return true;
    }
}