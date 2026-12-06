import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();
        for (int[] edge : pairs) {
            adj.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
            balance.put(edge[0], balance.getOrDefault(edge[0], 0) + 1);
            balance.put(edge[1], balance.getOrDefault(edge[1], 0) - 1);
        }
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> i : balance.entrySet()) {
            if (i.getValue() == 1) {
                start = i.getKey();
                break;
            }
        }
        int[][] res = new int[pairs.length][2];
        int write_idx = pairs.length - 1;
        Deque<Integer> st = new ArrayDeque<>();
        st.push(start);
        int pnode = -1;
        boolean hasP = false;
        while (!st.isEmpty()) {
            int curr = st.peek();
            Deque<Integer> neigQ = adj.get(curr);
            if (neigQ != null && !neigQ.isEmpty()) {
                int next = neigQ.pop();
                st.push(next);
            } else {
                st.pop();
                if (hasP) {
                    res[write_idx--] = new int[]{curr, pnode};
                }
                pnode = curr;
                hasP = true;
            }
        }
        return res;
    }
}