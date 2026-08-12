import java.io.IOException;
import java.io.InputStream;

/**
 * FastScanner - Extreme performance byte-buffer InputStream reader.
 * 
 * Performance:
 * - Directly reads raw bytes into a 64KB buffer (`1 << 16` bytes) and parses primitives.
 * - Up to 10x to 15x faster than standard java.util.Scanner.
 * - Ideal for competitive programming problems on EIU OJ with huge inputs (10^6+ integers).
 */
public class FastScanner {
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
