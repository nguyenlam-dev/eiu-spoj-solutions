import java.util.Arrays;
import java.util.Scanner;

class EIALPHABET {
    static char[] alphabet = new char[] { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o',
            'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y',
            'z' };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int sentenceNumber = Integer.parseInt(sc.nextLine());

        String[] sentences = new String[sentenceNumber];

    
        for (int order = 0; order < sentenceNumber; order++) {
            sentences[order] = sc.nextLine().toLowerCase();
        }

        
        for (int order = 0; order < sentences.length; order++) {
            char[] charArray = sentences[order].toCharArray();

            boolean[] flags = new boolean[26];
            Arrays.fill(flags, false);

            for (int i = 0; i < flags.length; i++) {
                for (int j = 0; j < charArray.length; j++) {
                    if (alphabet[i] == charArray[j]){
                        flags[i] = true;
                        break;
                    }
                }
            }

            StringBuilder noOccurCharacters = new StringBuilder();

            for (int i = 0; i < flags.length; i++) {
                if (!flags[i]) {
                    noOccurCharacters.append(alphabet[i]);
                }
            }

            if (noOccurCharacters.length() == 0) {
                sb.append("pangram\n");
            } else {
                sb.append("missing ").append(noOccurCharacters.toString()).append("\n");
            }
        }
        System.out.println(sb);
        sc.close();
    }
}
