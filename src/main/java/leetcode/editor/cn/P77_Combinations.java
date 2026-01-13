package leetcode.editor.cn;

import java.util.ArrayList;
import java.util.List;

/**
 * 组合
 * @author gzc
 * @date 2026-01-13 21:57:49
 */
public class P77_Combinations{
	 public static void main(String[] args) {
	 	 //测试代码
	 	 Solution solution = new P77_Combinations().new Solution();
		 solution.combine(4, 4);
	 }
	 
//力扣代码
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {

	private List<List<Integer>> res;
	private List<Integer> path;

    public List<List<Integer>> combine(int n, int k) {
		this.res = new ArrayList<>();
		this.path = new ArrayList<>(k);
		backtrack(1, n, k);

        return res;
    }

	private void backtrack(int begin, int n, int k){
		if (path.size() == k){
			res.add(new ArrayList<>(path));
			return;
		}

		// 剪枝：
		// 还需要选择的元素个数：k - path.size()
		for (int i = begin; i <= n - (k - path.size()) + 1; i++) {
			path.add(i);
			backtrack(i + 1, n, k);
			path.remove(path.size()-1);
		}

	}
}
//leetcode submit region end(Prohibit modification and deletion)

}
