class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int[] s1Freq = new int[26];
        int[] s2Freq = new int[26]; 
        for(char ch : s1.toCharArray()){
            s1Freq[ch - 'a']++;
        }
        for(int i=0; i<s1.length(); i++){
            s2Freq[s2.charAt(i) - 'a']++;
        }
        if(Arrays.equals(s1Freq, s2Freq)) return true;
        int low = 0;
        int high = s1.length() - 1;
        while(high < s2.length()-1){
            s2Freq[s2.charAt(low) - 'a']--;
            low++;
            high++;
            s2Freq[s2.charAt(high) - 'a']++;
            if(Arrays.equals(s1Freq, s2Freq)) return true;
        }
        return false;
    }
}
