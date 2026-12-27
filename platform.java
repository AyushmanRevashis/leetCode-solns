import java.util.Arrays;

public class platform {
    public static int findPlatform(int[] arv, int[] dep) {
        Arrays.sort(arv);
        Arrays.sort(dep);
        int platform = 0, maxPlatform = 0;
        int n = arv.length, i = 0, j = 0;
        while (i < n && j < n) {
            if (arv[i] < dep[j]) {
                platform++;
                i++;
            } else {
                platform--;
                j++;
            }
            maxPlatform = Math.max(maxPlatform, platform);
        }
        return maxPlatform;
    }
}
