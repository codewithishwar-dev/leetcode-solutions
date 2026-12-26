
class Solution:
    def flipLights(self, n: int, presses: int) -> int:

        n = min(n, 6)

        # Initially, all bulbs are ON
        states = {(1 << n) - 1}

        all_mask = (1 << n) - 1

        even_mask = 0
        odd_mask = 0
        three_mask = 0

        for i in range(n):
            if i % 2 == 0:
                odd_mask |= (1 << i)
            else:
                even_mask |= (1 << i)

            if i % 3 == 0:
                three_mask |= (1 << i)

        # Perform exactly 'presses' operations
        for _ in range(presses):

            next_states = set()

            for state in states:

                # Button 1: Flip all bulbs
                next_states.add(state ^ all_mask)

                # Button 2: Flip even-positioned bulbs
                next_states.add(state ^ even_mask)

                # Button 3: Flip odd-positioned bulbs
                next_states.add(state ^ odd_mask)

                # Button 4: Flip positions 1, 4, 7...
                next_states.add(state ^ three_mask)

            states = next_states

        return len(states)
