import java.io.IOException;
import java.io.InputStream;

public class EIUGIFT1 {
    static FastScanner scanner = new FastScanner();

    public static void main(String[] args) throws Exception{
        int numberOfGifts = scanner.nextInt();
        int numberOfWrappers = scanner.nextInt();

        int[] gifts = inputArray(numberOfGifts);
        int[] wrappers = inputArray(numberOfWrappers);

        int giftIndex = 0;
        int wrapperIndex = 0;

        int wrappedGift = 0;

        while (giftIndex < gifts.length && wrapperIndex < wrappers.length) {
            int currentGift = gifts[giftIndex];
            int currentWrapper = wrappers[wrapperIndex];

            // Gift size match with wrapper size.
            if (currentGift * 2 <= currentWrapper && currentWrapper <= currentGift * 3) {
                wrappedGift++;
                giftIndex++;
                wrapperIndex++;
                // Wrapper size smaller than gift size
            } else if (currentWrapper < currentGift * 2) {
                wrapperIndex++;

                // Wrapper size larger than gift size
            } else {
                giftIndex++;
            }
        }

        System.out.print(wrappedGift);
    }

    static int[] inputArray(int numberOfObjects) throws Exception{
        int[] array = new int[numberOfObjects];
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
        }
        return array;
    }

    static class FastScanner {
        private static final int BUFFER_SIZE = 1 << 16;

        private final InputStream in;
        private final byte[] buffer = new byte[BUFFER_SIZE];

        private int pointer = 0;
        private int length = 0;

        public FastScanner() {
            this(System.in);
        }

        public FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (pointer >= length) {
                length = in.read(buffer);
                pointer = 0;

                if (length == -1) {
                    return -1;
                }
            }
            return buffer[pointer++];
        }

        public int nextInt() throws IOException {
            int character = read();

            while (character <= 32) {
                if (character == -1) {
                    return -1;
                }
                character = read();
            }

            int sign = 1;

            if (character == '-') {
                sign = -1;
                character = read();
            }

            int number = 0;

            while (character >= '0' && character <= '9') {
                number = (number * 10) + (character - '0');
                character = read();
            }

            return number * sign;
        }

        public long nextLong() throws IOException {
            int character = read();

            while (character <= 32) {
                if (character == -1) {
                    return -1;
                }
                character = read();
            }

            int sign = 1;

            if (character == '-') {
                sign = -1;
                character = read();
            }

            long number = 0;

            while (character >= '0' && character <= '9') {
                number = (number * 10) + (character - '0');
                character = read();
            }

            return number * sign;
        }
    }
}
