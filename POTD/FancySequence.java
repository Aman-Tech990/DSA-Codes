class Fancy {
    int MOD = 1_000_000_007;

    long add = 0;
    long mul = 1;
    List<Long> list;

    private long computePower(long x, long n) {
        if (n == 0)
            return 1;

        long half = computePower(x, n / 2);
        long res = (half * half) % MOD;
        if (n % 2 == 1) {
            return (x * res) % MOD;
        }
        return res;
    }

    public Fancy() {
        list = new ArrayList<>();
    }

    public void append(int val) {
        long x = ((val - add) % MOD + MOD) % MOD;
        long inv = computePower(mul, MOD - 2) % MOD;
        list.add((x * inv) % MOD);
    }

    public void addAll(int inc) {
        add = (add + inc) % MOD;
    }

    public void multAll(int m) {
        add = (add * m) % MOD;
        mul = (mul * m) % MOD;
    }

    public int getIndex(int idx) {
        if (idx >= list.size())
            return -1;
        long val = ((list.get(idx) * mul) % MOD + add) % MOD;
        return (int) val;
    }
}

/**
 * Your Fancy object will be instantiated and called as such:
 * Fancy obj = new Fancy();
 * obj.append(val);
 * obj.addAll(inc);
 * obj.multAll(m);
 * int param_4 = obj.getIndex(idx);
 */