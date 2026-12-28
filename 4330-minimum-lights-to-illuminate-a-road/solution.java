class Solution {
    public int minLights(int[] lights) {
        final int n = lights.length;
        final int[] coverageDelta = buildCoverageDelta(lights);

        int activeBulbs = 0;
        int darkRun = 0;
        int additionalBulbs = 0;

        for (int i = 0; i < n; i++) {
            activeBulbs += coverageDelta[i];

            if (activeBulbs > 0) {
                additionalBulbs += bulbsNeeded(darkRun);
                darkRun = 0;
            } else {
                darkRun++;
            }
        }

        return additionalBulbs + bulbsNeeded(darkRun);
    }

    private int[] buildCoverageDelta(int[] lights) {
        final int n = lights.length;
        final int[] delta = new int[n + 1];

        for (int i = 0; i < n; i++) {
            final int reach = lights[i];
            if (reach > 0) {
                delta[Math.max(0, i - reach)]++;
                delta[Math.min(n - 1, i + reach) + 1]--;
            }
        }
        return delta;
    }

    private int bulbsNeeded(int darkLength) {
        return (darkLength + 2) / 3;
    }
}
