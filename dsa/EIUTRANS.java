import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class EIUTRANS {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        int beoWords = reader.nextInt();
        int mWords = reader.nextInt();
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < mWords; i++) {
            String aLanguage = reader.next();
            String bLanguage = reader.next();
            map.put(aLanguage, bLanguage);
        }
        for (int i = 0; i < beoWords; i++) {
            String word = reader.next();
            sb.append(getTranslation(word, map)).append(" ");
        }   
        System.out.println(sb);
    }

    static String getTranslation(String word, Map<String, String> map) {
        if (map.containsKey(word)) {
            if (word.length() <= map.get(word).length()) {
                return word;
            } else {
                return map.get(word);
            }
        }
        return "";
    }

    public static class InputReader {
        StringTokenizer tokenizer;
        BufferedReader reader;
        String token;
        String temp;

        public InputReader(InputStream stream) {
            tokenizer = null;
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        public InputReader(FileInputStream stream) {
            tokenizer = null;
            reader = new BufferedReader(new InputStreamReader(stream));
        }

        public String nextLine() throws IOException {
            return reader.readLine();
        }

        public String next() {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                try {
                    if (temp != null) {
                        tokenizer = new StringTokenizer(temp);
                        temp = null;
                    } else {
                        tokenizer = new StringTokenizer(reader.readLine());
                    }
                } catch (IOException e) {
                }
            }
            return tokenizer.nextToken();
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }
    }
}
