/*
# 907. Sum of Subarray Minimums

**Approach:** Monotonic Stack + Contribution Technique

## Intuition

Instead of generating all possible subarrays and finding their minimum, calculate how many subarrays consider each element as their minimum.

We find the contribution of every element to the final sum.

## Contribution Formula

For every element `arr[i]`, find:

- **NSL:** Nearest Smaller Element to Left.
- **NSR:** Nearest Smaller Element to Right.

Number of subarrays in which `arr[i]` is the minimum:

`(i - NSL[i]) * (NSR[i] - i)`

Contribution of each element:

`arr[i] * (i - NSL[i]) * (NSR[i] - i)`

Final Answer:

`Sum of contributions of all elements % (10^9 + 7)`

## Handling Duplicates (Important!)

We use different comparison operators while finding NSL and NSR to avoid counting the same subarray multiple times when duplicate minimum elements exist.

| Boundary | Stack Pop Condition |
|----------|---------------------|
| NSL      | `arr[st.peek()] > arr[i]` |
| NSR      | `arr[st.peek()] >= arr[i]` |

- NSL: Equal elements are retained in the stack.
- NSR: Equal elements are popped.
- This assigns ownership of subarrays containing duplicate minimums to the leftmost equal element.

## Key Implementation Points

1. Store indices in the stack instead of values to calculate distances.
2. If NSL doesn't exist, use `-1`.
3. If NSR doesn't exist, use `n`.
4. Use `long` for multiplication to avoid integer overflow.
5. Apply modulo during contribution calculation and answer accumulation.

## Complexity Analysis

- **Time Complexity:** `O(n)` - Each element is pushed and popped at most once per traversal.
- **Space Complexity:** `O(n)` - For NSL, NSR and the stack.

## Key Takeaway

The main idea is to find the contribution of each element in forming the sum of minimums of all possible subarrays, rather than explicitly generating every subarray.
  */

class Solution {
    public int sumSubarrayMins(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int nsl[] = new int[arr.length];

        for(int i=0;i<arr.length;i++) {
            while(!st.isEmpty() && arr[st.peek()]>arr[i]) {
                st.pop();
            }
            if(st.isEmpty()) {
                nsl[i]=-1;
            }
            else {
                nsl[i]=st.peek();
            }
            st.push(i);
        }

        st = new Stack<>();

        int nsr[] = new int[arr.length];
        for(int i=arr.length-1;i>=0;i--) {
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]) {
                st.pop();
            }
            if(st.isEmpty()) 
            nsr[i] = arr.length;
            else
            nsr[i]=st.peek();

            st.push(i);
        }

        long ans = 0;
        long mod = 1000000007L;

        for(int i=0;i<arr.length;i++) {
            ans = ans%mod + ((long)arr[i]%mod*((long)(i-nsl[i])%mod*(long)(nsr[i]-i)%mod)%mod)%mod;
        }

        return (int)ans;
    }
}
