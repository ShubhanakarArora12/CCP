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

    static int weight(int x, int y) {
        return x == y ? 2 : 1;
    }

    public static void main(String[] args) throws IOException {
        FastScanner sc = new FastScanner(System.in);
        StringBuilder sb = new StringBuilder();

        int t = sc.nextInt();
        if (t == -1) return;

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            for (int i = 0; i < n; i++) b[i] = sc.nextInt();

            long curr = weight(a[n - 1], b[n - 1]);
            for (int i = 0; i < n - 1; i++) {
                curr += weight(b[i], a[i + 1]) + weight(a[i], b[i + 1]);
            }

            long ans = curr;
            for (int i = 0; i < n - 1; i++) {
                curr += weight(a[i], b[i]) - weight(a[i], b[i + 1]);
                if (curr > ans) {
                    ans = curr;
                }
            }

            sb.append(ans).append("\n");
        }

        System.out.print(sb);
    }
}
