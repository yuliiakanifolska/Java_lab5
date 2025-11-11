package task3;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;

public class DecryptingReader extends FilterReader {
    private final char key;

    public DecryptingReader(Reader in, char key) {
        super(in);
        this.key = key;
    }

    @Override
    public int read() throws IOException {
        int r = super.read();
        if (r == -1) return -1;
        char dec = ShiftChar.decrypt((char) r, key);
        return dec;
    }

    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        int n = super.read(cbuf, off, len);
        if (n <= 0) return n;
        for (int i = 0; i < n; i++) {
            cbuf[off + i] = ShiftChar.decrypt(cbuf[off + i], key);
        }
        return n;
    }
}
