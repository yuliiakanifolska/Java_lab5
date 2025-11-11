package task3;

public final class ShiftChar {
    private ShiftChar() {}
    private static final int MOD = 1 << 16;

    public static char encrypt(char ch, char key) {
        int c = ch;
        int k = key;
        int res = (c + k) % MOD;
        return (char) res;
    }

    public static char decrypt(char ch, char key) {
        int c = ch;
        int k = key;
        int res = (c - k) % MOD;
        if (res < 0) res += MOD;
        return (char) res;
    }
}
