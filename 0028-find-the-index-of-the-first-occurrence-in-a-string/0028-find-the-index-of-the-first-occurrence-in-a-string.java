class Solution {
    public int strStr(String haystack, String needle) {
        int i = 0;
        int j = 0;
        while (i < haystack.length()) {
            //  j = 0;
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == needle.length()) {
                    return i - needle.length();
                }
            } else {
                i = i - j + 1;
                j = 0;
            }

        }

        return -1;
    }
}