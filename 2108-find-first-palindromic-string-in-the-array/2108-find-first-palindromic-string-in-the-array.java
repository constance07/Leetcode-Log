class Solution {
    public String firstPalindrome(String[] words) {
        boolean isPalindrome = true;

        for(int i = 0; i < words.length; i++){
            isPalindrome = true;

            for(int j = 0; j < words[i].length(); j++){
                if(j + 1 < words[i].length()){
                    if(words[i].charAt(j) != words[i].charAt(words[i].length() - (j + 1))){
                        isPalindrome = false;
                        continue;
                    }
                }
            }

            if(isPalindrome){
                return words[i];
            }
        }

       return ""; 
    }
}