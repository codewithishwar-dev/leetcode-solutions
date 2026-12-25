
class Solution {
    public int flipLights(int n, int presses) {

        n = Math.min(n, 6);

        Set<Integer> states = new HashSet<>();
        states.add((1 << n) - 1);

        for (int p = 0; p < presses; p++) {
            Set<Integer> nextStates = new HashSet<>();

            for (int state : states) {

                // Button 1: Flip all bulbs
                nextStates.add(state ^ ((1 << n) - 1));

                // Button 2: Flip even-indexed bulbs
                int evenMask = 0;
                for (int i = 1; i < n; i += 2) {
                    evenMask |= (1 << i);
                }
                nextStates.add(state ^ evenMask);

                // Button 3: Flip odd-indexed bulbs
                int oddMask = 0;
                for (int i = 0; i < n; i += 2) {
                    oddMask |= (1 << i);
                }
                nextStates.add(state ^ oddMask);

                // Button 4: Flip bulbs at positions 1, 4, 7...
                int threeMask = 0;
                for (int i = 0; i < n; i += 3) {
                    threeMask |= (1 << i);
                }
                nextStates.add(state ^ threeMask);
            }

            states = nextStates;
        }

        return states.size();
    }
}
