// 691. Stickers to Spell Word
// https://leetcode.com/problems/stickers-to-spell-word/
// Hard | Java | Accepted 2026-12-29
// Runtime 18 ms | Memory 46 MB

class Solution {
    // Memoization table: dp[mask] stores the minimum number of stickers needed
    // to cover the characters of `target` whose bits are set to 1 in `mask`.
    // Size is 2^(target.length()) since target.length() <= 15 (max 32,768 states).
    int[] dp;

    public int minStickers(String[] stickers, String target) {
        dp = new int[1 << target.length()];
        Arrays.fill(dp, -1);

        // Initialize mask with 1s for every character index in target.
        // 1 = character still needed, 0 = character already covered.
        int mask = 0;
        for (int i = 0; i < target.length(); i++) {
            mask |= (1 << i);
        }

        // Track which unique letters are required by target.
        boolean[] present = new boolean[26];
        for (char t : target.toCharArray()) {
            present[t - 'a'] = true;
        }

        // Track which unique letters exist across all available stickers.
        boolean[] possible = new boolean[26];
        for (String s : stickers) {
            for (char c : s.toCharArray()) {
                possible[c - 'a'] = true;
            }
        }

        // Early exit: since we have infinite copies of each sticker, target is
        // impossible iff it requires a letter that doesn't appear in any sticker.
        // This also guarantees recurse() will always find a valid answer (no overflow).
        for (int i = 0; i < 26; i++) {
            if (present[i] && !possible[i]) {
                return -1;
            }
        }

        return recurse(stickers, mask, target);
    }

    public int recurse(String[] stickers, int mask, String target) {
        // Base case: all bits are 0, meaning every character in target is covered.
        if (mask == 0) {
            return 0;
        }

        // Return cached result if we've already solved this exact remaining mask.
        if (dp[mask] != -1) {
            return dp[mask];
        }

        int min = Integer.MAX_VALUE;

        // We don't need a stickerIndex in our DP state because stickers have
        // infinite supply and order doesn't matter—only `mask` defines the subproblem.
        for (String s : stickers) {
            // Find the first (lowest-index) uncovered character in target.
            int num = Integer.numberOfTrailingZeros(mask);

            // Save current mask so we can restore it before trying the next sticker.
            int temp = mask;

            // Optimization / Gatekeeper: skip stickers that don't cover the lowest
            // uncovered bit. This forces a canonical order so we don't waste time
            // exploring duplicate permutations (e.g., [A, B] vs [B, A]) and guarantees
            // `mask` strictly shrinks on every recursive call.
            if (s.indexOf(target.charAt(num)) < 0) {
                continue;
            }

            // Spend every letter of the current sticker against any matching,
            // still-uncovered position in target.
            for (char c : s.toCharArray()) {
                for (int i = 0; i < target.length(); i++) {
                    // Must check `!= 0` (not `== 1`) because `mask & (1 << i)` is a power of 2.
                    if ((mask & (1 << i)) != 0 && target.charAt(i) == c) {
                        mask &= ~(1 << i); // Flip bit i from 1 to 0 (mark covered).
                        break;             // Stop so 1 sticker letter only covers 1 slot.
                    }
                }
            }

            // Try finishing the remaining uncovered letters and keep the minimum count.
            min = Math.min(min, 1 + recurse(stickers, mask, target));

            // Backtrack: restore mask for the next sticker iteration.
            mask = temp;
        }

        // Cache and return the minimum stickers needed for this mask.
        return dp[mask] = min;
    }
}
