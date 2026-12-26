class Solution {

    private static final int MAX_BULB = 100;

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn = new boolean[MAX_BULB + 1];

        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> result = new ArrayList<>();
        for (int bulb = 1; bulb <= MAX_BULB; bulb++) {
            if (isOn[bulb]) {
                result.add(bulb);
            }
        }
        return result;
    }
}
