class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoding = new StringBuilder();

        for (String s : strs) {
            encoding.append(s.length());
            encoding.append("#");
            encoding.append(s);
        }

        return encoding.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<>();

        int i = 0;

        while (i < str.length()) {
            int j = i;

            // Find the delimiter
            while (str.charAt(j) != '#') {
                j++;
            }

            // Read the entire length
            int numChars = Integer.parseInt(str.substring(i, j));

            int startIdx = j + 1;
            int endIdx = startIdx + numChars;

            decoded.add(str.substring(startIdx, endIdx));

            // Move to the next encoded string
            i = endIdx;
        }

        return decoded;
    }
}