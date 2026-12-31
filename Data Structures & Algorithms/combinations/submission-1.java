class Solution {
    private void dfs(int i, int n, int k, List<List<Integer>> res, List<Integer> comb) {
        if (comb.size() == k) {                      // full: save a copy
            res.add(new ArrayList<>(comb));
            return;
        }
        if (comb.size() + (n - i + 1) < k) return;   // not enough numbers left

        comb.add(i);                                 // take i
        dfs(i + 1, n, k, res, comb);
        comb.remove(comb.size() - 1);                // undo

        dfs(i + 1, n, k, res, comb);                 // skip i
    }

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(1, n, k, res, new ArrayList<>());
        return res;
    }
}