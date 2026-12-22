class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        if(map.size()<=k){
            return 0;
        }
        int a=map.size()-k;
        int ans=0;
        
         char k1='A';
        while(a>0){
           int min=Integer.MAX_VALUE;
            for(char key:map.keySet()){
                if(map.get(key)<min){
                    k1=key;
                    min=map.get(key);
                    
                }
            }
            if(map.containsKey(k1)){
                map.remove(k1);
            }
            a--;
            
            ans+=min;
            


        }
        return ans;


    }
}