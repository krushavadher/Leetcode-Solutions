class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();

        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        HashSet<String> set=new HashSet<>();

        for(String key:map.keySet()){
            if(map.get(key)==1){
                set.add(key);
            }
        }

        for(String s:arr){

            if(set.contains(s)){
                k--;
            }
            if(k==0){
                return s;
            }
        }
        return "";


    }
}