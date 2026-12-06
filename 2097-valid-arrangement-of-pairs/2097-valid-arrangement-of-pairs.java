class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> degree = new HashMap<>();
        Map<Integer, Deque<Integer>> adj = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            degree.put(start, degree.getOrDefault(start, 0) + 1);
            degree.put(end, degree.getOrDefault(end, 0) - 1);

            adj.computeIfAbsent(start, k -> new ArrayDeque<>())
               .addLast(end);
        }

        int start = pairs[0][0];

        for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
            if (entry.getValue() == 1)
                start = entry.getKey();
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> res = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int val = stack.peek();
            Deque<Integer> ad = adj.get(val);

            if (ad == null || ad.isEmpty()) {
                res.add(stack.pop());
            } else {
                stack.push(ad.removeLast());
            }
        }

        Collections.reverse(res);

        int[][] ans = new int[pairs.length][2];

        for (int i = 1; i < res.size(); i++) {
            ans[i - 1][0] = res.get(i - 1);
            ans[i - 1][1] = res.get(i);
        }

        return ans;
    }
}