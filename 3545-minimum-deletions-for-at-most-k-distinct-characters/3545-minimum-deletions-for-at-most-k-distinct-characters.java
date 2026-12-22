class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        for(int i = 0; i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }

        List<Integer> list = new ArrayList<>();
        for(Integer ele : map.values()){
            list.add(ele);
        }
        Collections.sort(list);
        int sum = 0;
        int dis = list.size() - k;
        for(int i = 0; i<dis ; i++){
            sum += list.get(i);
            // if((sum - k) <= 0){
            //     return list.get(i);
            // }
        }
    return sum;
    }
}