public class bulbSwitch {
    public int minSwitches(int[] bulbs) {
        int switchCount = 0;
        int current = -1;
        for (int b : bulbs) {
            if (switchCount % 2 == 0) {
                current = b;
            } else {
                current = 1 - b;
            }
            if (current == 0)
                switchCount++;
            else
                continue;
        }
        return switchCount;
    }
}
