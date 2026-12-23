class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        if(map.size() <= k){
            return 0;
        }

        List<Integer> list = new ArrayList<>();
        for (Integer ele : map.values()) {
            list.add(ele);
        }
        Collections.sort(list);
        int sum = 0;
        int dis = list.size() - k;

        // iterate till the required values to be removed not till the last
        for (int i = 0; i < dis; i++) {
            sum += list.get(i);
        }
        return sum;
    }
}