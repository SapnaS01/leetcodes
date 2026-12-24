class Solution {
    public int bulbSwitch(int n) {
        long x = n;

        while (x * x > n) {
            x = (x + n / x) / 2;
        }
        return (int) x;
    }
}


// class Solution {
//     public int bulbSwitch(int n) {
//         int low = 0;
//         int high = n;

//         while (low < high) {
//             int mid = low + (high - low + 1) / 2;
//             if (mid <= n / mid) {  
//                 low = mid;
//             } else {
//                 high = mid - 1;
//             }
//         }
//         return low;
//     }
// }
