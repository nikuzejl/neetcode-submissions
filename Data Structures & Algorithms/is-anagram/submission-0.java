class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sOrdered = s.toCharArray();
        Arrays.sort(sOrdered);

        char[] tOrdered = t.toCharArray();
        Arrays.sort(tOrdered);
        
        return Arrays.equals(sOrdered, tOrdered);
    }
}