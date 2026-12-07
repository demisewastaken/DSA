class Solution {
    public int minimumBuckets(String hamsters) {
        char[] array = hamsters.toCharArray();
        int min = 0;
        int n = hamsters.length();
        if (n == 1) return array[0] == 'H' ? -1 : 0;
        if (array[0] == 'H' && array[1] == 'H') return -1;
        if (array[0] == 'H') {
            min++;
            array[1] = '1';
        }

        for (int i = 1; i < n - 1; i++) {
            if (array[i] == 'H') {
                if (array[i - 1] == '1') continue;
                if (array[i+1] == '.') {
                    min++;
                    array[i+1] = '1';
                } else if (array[i - 1] == '.') {
                    min++;
                    array[i - 1] = '1';
                } else {
                    return -1;
                }
            }
        }
        if (array[n - 1] == 'H' && array[n-2] == '1') return min;
        if (array[n - 1] == 'H' && array[n - 2] == 'H') return -1;
        if (array[n - 1] == 'H' && array[n - 2] == '.') {
            min++;
        }
        return min;
    }
}