package leetcode.editor.cn;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 组合总和
 * @author gzc
 * @date 2026-01-15 00:40:45
 * 手撕
 * 下次改进
 * 1.减少加减运算：你目前在循环里修改了 target 的值（-= 和 +=）。其实可以直接把 target - candidates[i] 传给下一层递归，这样回溯时就不需要手动 += 恢复 target 了，代码更简洁。
 * 注意点
 * 1.还是需要有begin参数，观察到结果序列都是升序的，否则会有重复问题
 */
public class P39_CombinationSum{
	 public static void main(String[] args) {
		//测试代码
		Solution solution = new P39_CombinationSum().new Solution();
		int[] candidate = new int[]{2,3,6,7};
		 List<List<Integer>> res = solution.combinationSum(candidate, 7);
		 System.out.println(res);

	 }
	 
//力扣代码
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {

	 List<List<Integer>> res;
	 List<Integer> path;
	 int len;

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
		res = new ArrayList<>();
		path = new ArrayList<>();
		len = candidates.length;

		backtrack(candidates, target, 0);

		return res;
	}

	public void backtrack(int[] candidates, int target, int begin){
		if (target < 0){
			return;
		}
		if (target == 0){
			res.add(new ArrayList<>(path));
			return;
		}

		for (int i = begin; i < len; i++) {
//			target -= candidates[i];
			path.add(candidates[i]);
			backtrack(candidates, target - candidates[i], i);
			path.removeLast();
//			target += candidates[i];
		}

	}
}
//leetcode submit region end(Prohibit modification and deletion)

}
