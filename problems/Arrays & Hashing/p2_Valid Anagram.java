// class Solution {
//     public boolean isAnagram(String s, String t) {
//         Map<Character,Integer> m1 = new HashMap<>();
//         Map<Character,Integer> m2 = new HashMap<>();
//         if (s.length() != t.length()) {
//     return false;
// }
//         for(int i =0;i<s.length();i++){
//             m1.put(s.charAt(i),m1.getOrDefault(s.charAt(i),0)+1);
//         }
//         for(int i =0;i<t.length();i++){
//             m2.put(t.charAt(i),m2.getOrDefault(t.charAt(i),0)+1);
//         }

//         for(int i =0;i<s.length();i++){
//             if(!(m1.get(s.charAt(i)).equals(m2.get(s.charAt(i))))){
//                 return false;
//             }
//         }
//         return true;
        
//     }
// }


//better appraoch
class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}