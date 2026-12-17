
class Solution {
    public String[] findWords(String[] words) {
        StringBuilder sb = new StringBuilder();

        ArrayList<Character> row1 = new ArrayList<>(
            Arrays.asList('q','w','e','r','t','y','u','i','o','p')
        );

        ArrayList<Character> row2 = new ArrayList<>(
            Arrays.asList('a','s','d','f','g','h','j','k','l')
        );

        ArrayList<Character> row3 = new ArrayList<>(
            Arrays.asList('z','x','c','v','b','n','m')
        );

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toLowerCase();

            char first = word.charAt(0);

            ArrayList<Character> row;

            if (row1.contains(first)) {
                row = row1;
            } 
            else if (row2.contains(first)) {
                row = row2;
            } 
            else {
                row = row3;
            }

            boolean valid = true;

            for (int j = 1; j < word.length(); j++) {
                if (!row.contains(word.charAt(j))) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                sb.append(words[i]).append(" ");
            }
        }

        return sb.toString().trim().isEmpty()
            ? new String[0]
            : sb.toString().trim().split(" ");
    }
}
