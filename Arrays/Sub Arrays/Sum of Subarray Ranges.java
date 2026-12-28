/*
# Sum of Subarray Ranges

**Approach:** Monotonic Stack + Contribution Technique

## Intuition

The range of a subarray is defined as:

`Maximum element - Minimum element`

Instead of generating all possible subarrays and finding their maximum and minimum, calculate the sum of contributions of all maximum elements and subtract the sum of contributions of all minimum elements.

`Answer = Sum of Subarray Maximums - Sum of Subarray Minimums`

We solve these two parts independently using Monotonic Stacks.

## 1. Sum of Subarray Minimums

For every element `arr[i]`, find:

- **NSL:** Nearest Smaller Element to Left.
- **NSR:** Nearest Smaller Element to Right.

Number of subarrays in which `arr[i]` is the minimum:

`(i - NSL[i]) * (NSR[i] - i)`

Contribution of each element:

`arr[i] * (i - NSL[i]) * (NSR[i] - i)`

### Handling Duplicates

| Boundary | Stack Pop Condition |
|----------|---------------------|
| NSL      | `arr[st.peek()] > arr[i]` |
| NSR      | `arr[st.peek()] >= arr[i]` |

This asymmetric comparison ensures that duplicate minimum elements do not cause double-counting.

## 2. Sum of Subarray Maximums

Similarly, for every element `arr[i]`, find:

- **NGL:** Nearest Greater Element to Left.
- **NGR:** Nearest Greater Element to Right.

Number of subarrays in which `arr[i]` is the maximum:

`(i - NGL[i]) * (NGR[i] - i)`

Contribution of each element:

`arr[i] * (i - NGL[i]) * (NGR[i] - i)`

### Handling Duplicates

| Boundary | Stack Pop Condition |
|----------|---------------------|
| NGL      | `arr[st.peek()] < arr[i]` |
| NGR      | `arr[st.peek()] <= arr[i]` |

This asymmetric comparison ensures that duplicate maximum elements do not cause double-counting.

## Final Answer

`Sum of Subarray Ranges = Sum of Subarray Maximums - Sum of Subarray Minimums`

## Key Implementation Points

1. Store indices in the stack instead of values to calculate distances.
2. If the nearest element doesn't exist on the left, use `-1`.
3. If the nearest element doesn't exist on the right, use `n`.
4. Use different comparison operators for left and right boundaries to handle duplicates.
5. Use `long` for contribution calculations if the constraints can cause integer overflow.

## Complexity Analysis

- **Time Complexity:** `O(n)` - Each element is pushed and popped at most once in each stack traversal.
- **Space Complexity:** `O(n)` - For boundary arrays and stacks.

## Key Takeaway

The main idea is to calculate the contribution of each element as a minimum and as a maximum across all subarrays.

Instead of explicitly generating every subarray, use four monotonic stack traversals to find the nearest smaller and greater elements, then subtract the sum of minimums from the sum of maximums.
  */

class Solution {
    private int sumOfSubArrayMin(int arr[]) {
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

            int ans = 0;

            for(int i=0;i<arr.length;i++) {
                ans += arr[i]*(i-nsl[i])*(nsr[i]-i);
            }

            return ans;
    }
    
    private int sumOfSubArrayMax(int arr[]) {
        Stack<Integer> st = new Stack<>();
            int ngl[] = new int[arr.length];

            for(int i=0;i<arr.length;i++) {
                while(!st.isEmpty() && arr[st.peek()]<arr[i]) {
                    st.pop();
                }
                if(st.isEmpty()) {
                    ngl[i]=-1;
                }
                else {
                    ngl[i]=st.peek();
                }
                st.push(i);
            }

            st = new Stack<>();

            int ngr[] = new int[arr.length];
            for(int i=arr.length-1;i>=0;i--) {
                while(!st.isEmpty() && arr[st.peek()]<=arr[i]) {
                    st.pop();
                }
                if(st.isEmpty()) 
                ngr[i] = arr.length;
                else
                ngr[i]=st.peek();

                st.push(i);
            }

            int ans = 0;

            for(int i=0;i<arr.length;i++) {
                ans += arr[i]*(i-ngl[i])*(ngr[i]-i);
            }

            return ans;
    }
    public int subarrayRanges(int[] arr) {
        // code here
        return sumOfSubArrayMax(arr)-sumOfSubArrayMin(arr);
    }
    
}
