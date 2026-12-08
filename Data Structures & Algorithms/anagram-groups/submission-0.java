class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String , List<String>> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();

        for(String str : strs){
            int[] freq = new int[28];
            for(int i = 0 ;i < str.length() ;i++){
                freq[str.charAt(i) - 'a']++;
            }

            String s = Arrays.toString(freq);

            map.putIfAbsent(s , new ArrayList<String>());

            map.get(s).add(str);
        }

        for(List<String> value : map.values()){
            res.add(value);
        }

        return res;


    }
}
