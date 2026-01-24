import java.io.*;
import java.util.*;

class EIUFOLTRE {
    static InputReader reader = new InputReader(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        int nFolders = reader.nextInt();

        Map<String, Folder> unMap = new HashMap<>();

        for (int i = 0; i < nFolders - 1; i++) {
            Folder firstFolder = unMap.computeIfAbsent(reader.next(), Folder::new);
            Folder secondFolder = unMap.computeIfAbsent(reader.next(), Folder::new);

            firstFolder.addFolder(secondFolder);
        }

        for (Folder folder : unMap.values()) {
            folder.sortAdjacentFolders();
        }

        Folder root = unMap.get(reader.next());
        depthFirstSearch(root);

        System.out.print(sb);
    }

    static void depthFirstSearch(Folder folder) {
        folder.visited = true;
        sb.append("-");
        for (int i = 1; i < folder.level; i++) {
            sb.append("---");
        }
        sb.append(folder.name).append("\n");

        for (Folder child : folder.children) {
            if (!child.visited) {
                child.level = folder.level + 1;
                depthFirstSearch(child);
            }
        }
    }

    static class Folder {
        String name;
        int level = 1;
        List<Folder> children = new ArrayList<>();
        boolean visited = false;

        public Folder(String name) {
            this.name = name;
        }

        public void sortAdjacentFolders() {
            children.sort((f1, f2) -> f1.name.compareToIgnoreCase(f2.name));
        }

        public void addFolder(Folder folder) {
            if (!children.contains(folder)) {
                children.add(folder);
            }
        }

    }

    static class InputReader {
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
