class Solution {
    public String minWindow(String s, String t) {
        int left = 0;
        int right = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        
        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        int start = 0;
        int required = map.size();
        int minLen = Integer.MAX_VALUE;
        int formed = 0;

        HashMap<Character, Integer> window = new HashMap<>();
        while(right < s.length()){
            char ch = s.charAt(right);
            window.put(ch, window.getOrDefault(ch, 0) + 1);

            if(map.containsKey(ch) && window.get(ch).intValue() == map.get(ch).intValue()){
                formed++;
            }

            while(required == formed) {
                int len = right - left + 1;

                if(len < minLen){
                    minLen = len;
                    start = left;
                }

                char leftChar = s.charAt(left);

                window.put(leftChar, window.get(leftChar) - 1);

                if(map.containsKey(leftChar) && window.get(leftChar) < map.get(leftChar)){
                    formed--;
                }
                left++;
            }
            right++;
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start+minLen);
    }
}
