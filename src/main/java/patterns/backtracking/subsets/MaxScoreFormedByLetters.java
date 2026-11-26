package patterns.backtracking.subsets;

//https://leetcode.com/problems/maximum-score-words-formed-by-letters/
public class MaxScoreFormedByLetters {
    int[] letterCnt;
    int[] score;

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        this.score = score;
        this.letterCnt = new int[26];
        for (char c : letters) {
            letterCnt[c - 'a']++;
        }

        return backtrack(0, words);
    }

    private int backtrack(int start, String[] words) {
        int max = 0;

        // Try every word from the current 'start' position to the end
        for (int i = start; i < words.length; i++) {
            int currentWordScore = getWordScoreIfPossible(words[i]);

            if (currentWordScore > 0) {
                // 1. Choose: Deduct letters
                for (char c : words[i].toCharArray()) letterCnt[c - 'a']--;

                // 2. Explore: Move to 'i + 1' and add current score
                int res = currentWordScore + backtrack(i + 1, words);
                max = Math.max(max, res);

                // 3. Un-choose (Backtrack): Restore letters
                for (char c : words[i].toCharArray()) letterCnt[c - 'a']++;
            }
        }

        return max;
    }

    // Combined check and score calculation for efficiency
    private int getWordScoreIfPossible(String word) {
        int wordScore = 0;
        int[] tempCnt = new int[26];
        boolean canForm = true;

        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            tempCnt[idx]++;
            if (tempCnt[idx] > letterCnt[idx]) {
                canForm = false;
                break;
            }
            wordScore += score[idx];
        }
        return canForm ? wordScore : -1;
    }
}
