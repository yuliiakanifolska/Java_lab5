package task3;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

public class EncryptingWriter extends FilterWriter {
    private final char key;

    public EncryptingWriter(Writer out, char key) {
        super(out);
        this.key = key;
    }

    @Override
    public void write(int c) throws IOException {
        super.write(ShiftChar.encrypt((char) c, key));
    }

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        char[] tmp = new char[len];
        for (int i = 0; i < len; i++) {
            tmp[i] = ShiftChar.encrypt(cbuf[off + i], key);
        }
        super.write(tmp, 0, len);
    }

}
