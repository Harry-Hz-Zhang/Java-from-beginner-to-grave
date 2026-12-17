import java.io.*;
import java.util.*;

public class Main {
    // SINGLE 只读一组，MULTI 先读组数 T，EOF 一直读到输入结束。
    enum Mode { SINGLE, MULTI, EOF }
    static final Mode MODE = Mode.MULTI;

    static final FastScanner in = new FastScanner(System.in);
    static final PrintWriter out = new PrintWriter(System.out);

    // 每次只处理一组数据。示例：读入 n 和 n 个整数，输出它们的和。
    static void solve() throws IOException {
        int n = in.nextInt();
        int[] a = in.nextIntArray(n);

        long sum = 0;
        for (int x : a) {
            sum += x;
        }
        out.println(sum);
    }

    public static void main(String[] args) throws IOException {
        switch (MODE) {
            case SINGLE -> solve();
            case MULTI -> {
                int t = in.nextInt();
                while (t-- > 0) {
                    solve();
                }
            }
            case EOF -> {
                while (in.hasNext()) {
                    solve();
                }
            }
        }
        out.flush(); // 交互题还要在每次发出询问后立即 flush。
    }

    static class FastScanner {
        private final BufferedReader reader;
        private StringTokenizer tokens = new StringTokenizer("");

        FastScanner(InputStream input) {
            reader = new BufferedReader(new InputStreamReader(input));
        }

        // 跳过空行，只检查是否还有数据，不取走下一个值。
        boolean hasNext() throws IOException {
            while (!tokens.hasMoreTokens()) {
                var line = reader.readLine();
                if (line == null) {
                    return false;
                }
                tokens = new StringTokenizer(line);
            }
            return true;
        }

        String next() throws IOException {
            if (!hasNext()) {
                throw new EOFException("Unexpected end of input");
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        double nextDouble() throws IOException {
            return Double.parseDouble(next());
        }

        int[] nextIntArray(int n) throws IOException {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = nextInt();
            }
            return a;
        }

        long[] nextLongArray(int n) throws IOException {
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = nextLong();
            }
            return a;
        }
    }
}
