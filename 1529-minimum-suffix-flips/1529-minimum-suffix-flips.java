class Solution {
    public int minFlips(String target) {
    int switchCount = 0;
    int current = -1;
    for (char b : target.toCharArray()) {
        current = switchCount % 2;
        if (current != b - '0')
            switchCount++;
    }
    return switchCount;
}
}