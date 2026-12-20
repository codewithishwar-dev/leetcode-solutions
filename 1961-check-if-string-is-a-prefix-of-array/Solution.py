
class Solution:
    def isPrefixString(self, s: str, words: List[str]) -> bool:
        result = ""

        for word in words:
            result += word

            if len(result) == len(s):
                return result == s

            if len(result) > len(s):
                return False

        return False
