/*
First let s identify all the bulbs that can touch/affect/toggle bulb X. Bulb X can only be toggled by other bulbs which are less than or equal to X.
  For example, 26 will never toggle bulb 23.
Secondly, for a bulb X what are the bulbs that can toggle X? 23 can never toggle 25. 
  We notice that a bulb X can only be toggled by divisors of X - including 1 and X itself.
Now let s consider prime numbers. Prime numbers by definition have exactly two divisors. 
  Any number with 2 divisors will never be ON at the end - because 1 will set it to ON and the second divisor (the prime number itself) will toggle it off.
With prime numbers gone, lets consider a composite number with an even number of divisors. Say 24. 
  The divisors of 24 are (1,2,3,4,6,8,12,24). Listing the divisors as pairs - (1, 24) (2,12), (3,8), (4,6) - pairs are crucial because one divisor will 
  set 24 to ON and the other divisor will set it to OFF. So, the net result is that those bulbs will NOT be ON at the end of the simulation - because they are initially OFF. 
  They are toggled an even number of times.
Now, we need to find numbers <=N which have an odd number of divisors. 
  This might not be intuitive immediately and this simulating the problem on paper helps. 
  If we consider a perfect square like 36 and write the divisors in pairs - (1,36), (2,18), (3, 12), (4, 9), (6,6). 
  Now, we can see that while all other divisors cancel each other out - (they toggle the bulb twice) - 6 has no counterpart to toggle the bulb off. 
  So, when there are 36 bulbs, 6 will always be ON at the end. The same holds true for perfect squares less than N - which are 1,4,9,16,25.
Based on the above inferences, we can see that we need to find the numbers less than N that are perfect squares. 
  We can calculate this (int) Math.sqrt(N) or have a simple for-loop to count (i*i) <=N
  */

class Solution {
    public int bulbSwitch(int n) {
        if(n==0)
        return 0;
        int ans = 1;
        for(int i=2;i*i<=n;i++) {
            ans++;
        }
        return ans;
    }
}
