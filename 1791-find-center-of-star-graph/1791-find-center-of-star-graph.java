class Solution {
    public int findCenter(int[][] edges) {
        int com1=edges[0][0];
        int com2=edges[0][1];

        int x=edges[1][0];
        int y=edges[1][1];

        if(com1==x || com1==y){
            return com1;
        }
        else{
            return com2;
        }

        
        
    }
}