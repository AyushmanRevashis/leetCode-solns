class Solution {
   public int countPrimes(int n) {
        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        int primeCount = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime[i]) {
                primeCount++;
            }
            for (int j = i * 2; j < n; j = j + i) {
                isPrime[j] = false;
            }
        }
        return primeCount;
    }
}