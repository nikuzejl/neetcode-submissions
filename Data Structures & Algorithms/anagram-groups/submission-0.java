class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramGroups = new HashMap<>();
        
        for (String s: strs){
            char[] sChars = s.toCharArray();
            if(sChars.length == 0)
                return [[""]];

            char[] sortedChars = Arrays.sort(sChars);
            String key = new String(sortedChars);
            if(anagramGroups.containsKey(key)){
                List<String> currentStrings = anagramGroups.get(key);
                currentStrings.add(s);
                anagramGroups.put(key, currentStrings);
            }
            else{
                anagramGroups.put(key, List.of(s));
            }
        }

        return anagramGroups.values();
    }
}
