class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0;
        int n = s.length();

        int[] freq = new int[26];

        int maxFreq = 0;
        int result = 0;

        for(int high=0; high<n; high++){
            char ch = s.charAt(high);
            freq[ch - 'A']++;

            maxFreq = Math.max(maxFreq, freq[ch-'A']);
            while((high-low+1) - maxFreq > k){
                freq[s.charAt(low) - 'A']--;
                low++;
            }
            result = Math.max(result, high-low+1);
        }
        return result;
    }
}
