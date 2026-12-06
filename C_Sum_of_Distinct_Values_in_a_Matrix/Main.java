import java.io.InputStream;
import java.io.IOException;

public class Main {
    static class FastScanner {
        private InputStream in;
        private byte[] buffer = new byte[1024 * 64];
        private int head = 0;
        private int tail = 0;

        public FastScanner(InputStream in) {
            this.in = in;
        }

        public int nextInt() throws IOException {
            int c = read();
            while (c <= 32) {
                if (c == -1) return -1;
                c = read();
            }
            int res = 0;
            while (c > 32) {
                res = res * 10 + c - '0';
                c = read();
            }
            return res;
        }

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) return -1;
            }
            return buffer[head++];
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner sc = new FastScanner(System.in);
        StringBuilder sb = new StringBuilder();

        int TestsNumT = sc.nextInt();
        if (TestsNumT == -1) return;

        while (TestsNumT-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();

            int maxVal = n + m;
            byte[] mask = new byte[maxVal + 1];

            for (int i = 0; i < x; i++) {
                mask[sc.nextInt()] |= 1;
            }
            for (int i = 0; i < y; i++) {
                mask[sc.nextInt()] |= 2;
            }

            int cntA = 0;
            int cntB = 0;
            int total = 0;
            int limit = n + m - 1;
            long ans = 0;

            for (int v = maxVal; v >= 1 && total < limit; v--) {
                byte state = mask[v];
                if (state == 3) {
                    ans += v;
                    total++;
                } else if (state == 1) {
                    if (cntA < n) {
                        ans += v;
                        cntA++;
                        total++;
                    }
                } else if (state == 2) {
                    if (cntB < m) {
                        ans += v;
                        cntB++;
                        total++;
                    }
                }
            }

            sb.append(ans).append("\n");
        }

        System.out.print(sb);
    }
}
