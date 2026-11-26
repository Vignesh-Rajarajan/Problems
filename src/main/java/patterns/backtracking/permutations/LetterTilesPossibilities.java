package patterns.backtracking.permutations;

//https://leetcode.com/problems/letter-tile-possibilities/
public class LetterTilesPossibilities {
    public int numTilePossibilities(String tiles) {
        int[] count = new int[26];

        for (char c : tiles.toCharArray()) count[c - 'A']++;
        return dfs(count);
    }

    public int dfs(int[] count) {

        int sum = 0;
        for (int i = 0; i < 26; i++) {
            if (count[i] == 0) continue; // Skip if we ran out of this letter

            //Every time you successfully pick a tile from the stockroom and put it on the table,
            //you have created a valid, unique sequence.
            sum++;

            // 2. Use the tile, The Choice: You take an 'A' out of the stockroom (count[i]--)
            // to see what sequences you can make starting with 'A'.
            count[i]--;

            // 3. Find all longer sequences using this tile as a prefix,
            // you go down the rabbit hole (sum += dfs(count)) to find all strings that start with that 'A'.
            sum += dfs(count);

            //You put the 'A' back into the stockroom (count[i]++).
            //Why? Because you need that 'A' available for when the loop moves to index i = 1 (the letter 'B').
            // If you didn't put it back, you could never find the sequence "BA" because
            // the 'A' would be "stuck" in the first position forever.
            count[i]++;
        }

        return sum;
    }

    public int numTilePossibilitiesGenerate(String tiles) {
        int[] count = new int[26];
        for (char c : tiles.toCharArray()) count[c - 'A']++;

        // We start with an empty StringBuilder to build our sequences
        return dfs(count, new StringBuilder());
    }

    private int dfs(int[] count, StringBuilder current) {
        int sum = 0;

        for (int i = 0; i < 26; i++) {
            if (count[i] == 0) continue;

            // 1. CHOOSE: Pick the character and add to our string
            char c = (char) ('A' + i);
            current.append(c);

            // Print the sequence we just formed
            System.out.println("Found: " + current.toString());

            sum++;
            count[i]--;

            // 2. EXPLORE: Go deeper to add more characters to this prefix
            sum += dfs(count, current);

            // 3. UN-CHOOSE (Backtrack):
            // Remove the last character and put the tile back in the 'stockroom'
            count[i]++;
            current.deleteCharAt(current.length() - 1);
        }

        return sum;
    }

    public static void main(String[] args) {
        LetterTilesPossibilities ltp = new LetterTilesPossibilities();
        System.out.println(ltp.numTilePossibilities("AAB"));
    }
}
