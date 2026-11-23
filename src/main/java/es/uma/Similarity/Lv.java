package es.uma.Similarity;
// Ref: https://www.geeksforgeeks.org/java-program-to-implement-levenshtein-distance-computing-algorithm/
// Java implementation of Levenshtein distance calculation
// Using Dynamic Programming (Optimised solution)

import java.util.*;

public class Lv {

	public static int computeLvDistance(String str1, String str2) {

		// Same recurrence as the full DP matrix, keeping only the previous and
		// current row: dp[i][j] = min(dp[i-1][j-1] + replace, dp[i-1][j] + 1, dp[i][j-1] + 1)
		int m = str2.length();
		int[] prev = new int[m + 1];
		int[] curr = new int[m + 1];
		for (int j = 0; j <= m; j++) {
			prev[j] = j;
		}

		for (int i = 1; i <= str1.length(); i++) {
			curr[0] = i;
			char c1 = str1.charAt(i - 1);
			for (int j = 1; j <= m; j++) {
				int replace = prev[j - 1] + NumOfReplacement(c1, str2.charAt(j - 1));
				int delete = prev[j] + 1;
				int insert = curr[j - 1] + 1;
				curr[j] = Math.min(replace, Math.min(delete, insert));
			}
			int[] tmp = prev;
			prev = curr;
			curr = tmp;
		}

		return prev[m];
	}

	// check for distinct characters
	// in str1 and str2

	static int NumOfReplacement(char c1, char c2) {
		return c1 == c2 ? 0 : 1;
	}

	// receives the count of different
	// operations performed and returns the
	// minimum value among them.

	static int minm_edits(int... nums) {

		return Arrays.stream(nums).min().orElse(
				Integer.MAX_VALUE);
	}

	// Driver Code
	public static void main(String args[]) {

		String s1 = "glomax";
		String s2 = "folmax";

		System.out.println(computeLvDistance(s1, s2));
	}
}