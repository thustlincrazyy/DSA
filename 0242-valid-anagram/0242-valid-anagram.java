
//1. Bruteforce approach --> TC:O(n^2), SC:O(n)
// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if (s.length() != t.length()) return false;

//         char[] b = t.toCharArray();
//         for (int i = 0; i < s.length(); i++) {
//             boolean found = false;
//             for (int j = 0; j < b.length; j++) {
//                 if (b[j] == s.charAt(i)) {
//                     b[j] = '#';        // mark as used
//                     found = true;
//                     break;
//                 }
//             }
//             if (!found) return false;
//         }
//         return true;
//     }
//     }

// //2. Better Approach --> TC-O(nlogn), SC-O(n)
// import java.util.Arrays;

// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if (s.length() != t.length()) return false;

//         char[] a = s.toCharArray();
//         char[] b = t.toCharArray();
//         Arrays.sort(a);
//         Arrays.sort(b);
//         return Arrays.equals(a, b);
//     }
// }


//3.Optimal --> TC-O(n), SC-O(1)
class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        // int count = 0;
        // for (int i = 0; i < s.length(); i++) {
        //     count += s.charAt(i);
        //     count -= t.charAt(i);
        // }

        // if (count != 0) return false;
        // return true;

        int[] count = new int[128];            // one counter per ASCII character
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i)]++;
            count[t.charAt(i)]--;
        }

        for (int c : count) {
            if (c != 0) return false;          // any leftover means mismatch
        }
        return true;
    }
    }
