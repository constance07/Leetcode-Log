class Solution {
    public int countKeyChanges(String s) {
        int changes = 0;

        for(int i = 0; i < s.length(); i++){
            if(i + 1 < s.length()){
                if(s.toLowerCase().charAt(i) != s.toLowerCase().charAt(i+1)){
                    changes++;
                }
            }
        }

        return changes;
    }
}