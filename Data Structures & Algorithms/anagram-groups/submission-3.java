class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramGroups = new HashMap<>();
        
        for (String s: strs){
            // if(s.isBlank())
            //     return List.of(List.of(""));

            char[] sortedChars = s.toCharArray();
            Arrays.sort(sortedChars);
            String key = new String(sortedChars);
            if(anagramGroups.containsKey(key)){
                List<String> currentStrings = anagramGroups.get(key);
                currentStrings.add(s);
                anagramGroups.put(key, currentStrings);
            }
            else{
                anagramGroups.put(key, new ArrayList<>(List.of(s)));
            }
        }

        return anagramGroups.values().stream().collect(Collectors.toList());
    }
}