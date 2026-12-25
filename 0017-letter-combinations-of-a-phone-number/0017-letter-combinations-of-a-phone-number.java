
class Solution {
    public List<String> letterCombinations(String digits) {
        String[] array = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        List<String> ans = new ArrayList<>();

        if (digits.length() == 0) {
            return ans;
        }

        for (int i = 0; i < digits.length(); i++) {
            String temp = array[digits.charAt(i) - '0'];

            List<String> current = new ArrayList<>();

            for (int j = 0; j < temp.length(); j++) {
                char c = temp.charAt(j);

                if (ans.size() == 0) {
                    current.add(c + "");
                } else {
                    for (int k = 0; k < ans.size(); k++) {
                        current.add(ans.get(k) + c);
                    }
                }
            }

            ans = current;
        }

        return ans;
    }
}
