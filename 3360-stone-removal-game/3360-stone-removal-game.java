class Solution {
    public boolean canAliceWin(int n) {
        int alice = 10;
        while (n > 0) {
            if (n < alice) {
                return false;
            }
            n -= alice;
            alice--;
            if (n < alice) {
                return true;
            }
            n -= alice;
            alice--;

        }
        return false;
    }
}