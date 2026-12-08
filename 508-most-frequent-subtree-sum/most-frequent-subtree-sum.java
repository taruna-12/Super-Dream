class Solution {
    private Map<Integer, Integer> freqMap = new HashMap<>();
    private int maxFreq = 0;

    public int[] findFrequentTreeSum(TreeNode root) {
        dfs(root);
        
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() == maxFreq) {
                result.add(entry.getKey());
            }
        }
        
        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }

    private int dfs(TreeNode node) {
        if (node == null) return 0;
        
        int sum = node.val + dfs(node.left) + dfs(node.right);
        int count = freqMap.getOrDefault(sum, 0) + 1;
        freqMap.put(sum, count);
        maxFreq = Math.max(maxFreq, count);
        
        return sum;
    }
}