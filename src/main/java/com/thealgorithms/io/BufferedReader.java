package com.thealgorithms.io;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Mimics the actions of the Original buffered reader
 * implements other actions, such as peek(n) to lookahead,
 * block() to read a chunk of size {BUFFER SIZE}
 * <p>
 * Author: Kumaraswamy B.G (Xoma Dev)
 */
public class BufferedReader {
private static final Logger log = LoggerFactory.getLogger(BufferedReader.class);

    private static final int DEFAULT_BUFFER_SIZE = 5;

    /**
     * The maximum number of bytes the buffer can hold.
     * Value is changed when encountered Eof to not
     * cause overflow read of 0 bytes
     */

    private int bufferSize;
    private final byte[] buffer;

    /**
     * posRead -> indicates the next byte to read
     */
    private int posRead = 0;
    private int bufferPos = 0;

    private boolean foundEof = false;

    private InputStream input;

    public BufferedReader(byte[] input) throws IOException {
        this(new ByteArrayInputStream(input));
		log.debug(">>> Entering BufferedReader(input={})", input);
    }

    public BufferedReader(InputStream input) throws IOException {
        this(input, DEFAULT_BUFFER_SIZE);
    }

    public BufferedReader(InputStream input, int bufferSize) throws IOException {
        this.input = input;
        if (input.available() == -1) {
            throw new IOException("Empty or already closed stream provided");
        }

        this.bufferSize = bufferSize;
        buffer = new byte[bufferSize];
    }

    /**
     * Reads a single byte from the stream
     */
    public int read() throws IOException {
		log.debug(">>> Entering read()");
        if (needsRefill()) {
            if (foundEof) {
                return -1;
            }
            // the buffer is empty, or the buffer has
            // been completely read and needs to be refilled
            refill();
        }
		log.debug("<<< Exiting read()");
        return buffer[posRead++] & 0xff; // read and un-sign it
    }

    /**
     * Number of bytes not yet been read
     */

    public int available() throws IOException {
		log.debug(">>> Entering available()");
        int available = input.available();
        if (needsRefill()) {
			log.debug("available(): available → {}", available);
            // since the block is already empty,
            // we have no responsibility yet
		log.debug("<<< Exiting available()");
            return available;
        }
        return bufferPos - posRead + available;
    }

    /**
     * Returns the next character
     */

    public int peek() throws IOException {
		log.debug(">>> Entering peek()");
        return peek(1);
    }

    /**
     * Peeks and returns a value located at next {n}
     */

    public int peek(int n) throws IOException {
        int available = available();
        if (n >= available) {
            throw new IOException("Out of range, available %d, but trying with %d".formatted(available, n));
        }
        pushRefreshData();

        if (n >= bufferSize) {
            throw new IllegalAccessError("Cannot peek %s, maximum upto %s (Buffer Limit)".formatted(n, bufferSize));
        }
        return buffer[n];
    }

    /**
     * Removes the already read bytes from the buffer
     * in-order to make space for new bytes to be filled up.
     * <p>
     * This may also do the job to read first time data (the whole buffer is empty)
     */

    private void pushRefreshData() throws IOException {
		log.debug(">>> Entering pushRefreshData()");
        for (int i = posRead, j = 0; i < bufferSize; i++, j++) {
            buffer[j] = buffer[i];
        }

        bufferPos -= posRead;
        posRead = 0;
		log.debug("pushRefreshData(): posRead → {}", posRead);

        // fill out the spaces that we've
        // emptied
        justRefill();
		log.debug("<<< Exiting pushRefreshData()");
    }

    /**
     * Reads one complete block of size {bufferSize}
     * if found eof, the total length of an array will
     * be that of what's available
     *
     * @return a completed block
     */
    public byte[] readBlock() throws IOException {
		log.debug(">>> Entering readBlock()");
        pushRefreshData();

        byte[] cloned = new byte[bufferSize];
        // arraycopy() function is better than clone()
        if (bufferPos >= 0) {
            System.arraycopy(buffer, 0, cloned, 0,
                // important to note that, bufferSize does not stay constant
                // once the class is defined. See justRefill() function
                bufferSize);
        }
        // we assume that already a chunk
        // has been read
        refill();
		log.debug("<<< Exiting readBlock()");
        return cloned;
    }

    private boolean needsRefill() {
		log.debug(">>> Entering needsRefill()");
		log.debug("<<< Exiting needsRefill()");
        return bufferPos == 0 || posRead == bufferSize;
    }

    private void refill() throws IOException {
		log.debug(">>> Entering refill()");
        posRead = 0;
		log.debug("refill(): posRead → {}", posRead);
        bufferPos = 0;
		log.debug("refill(): bufferPos → {}", bufferPos);
        justRefill();
		log.debug("<<< Exiting refill()");
    }

    private void justRefill() throws IOException {
		log.debug(">>> Entering justRefill()");
        assertStreamOpen();

        // try to fill in the maximum we can until
        // we reach EOF
        while (bufferPos < bufferSize) {
            int read = input.read();
			log.debug("justRefill(): read → {}", read);
            if (read == -1) {
                // reached end-of-file, no more data left
                // to be read
                foundEof = true;
				log.debug("justRefill(): foundEof → {}", foundEof);
                // rewrite the BUFFER_SIZE, to know that we've reached
                // EOF when requested refill
                bufferSize = bufferPos;
				log.debug("justRefill(): bufferSize → {}", bufferSize);
            }
            buffer[bufferPos++] = (byte) read;
        }
		log.debug("<<< Exiting justRefill()");
    }

    private void assertStreamOpen() {
		log.debug(">>> Entering assertStreamOpen()");
        if (input == null) {
			log.warn("Throwing IllegalStateException from assertStreamOpen()");
		log.debug("<<< Exiting assertStreamOpen()");
            throw new IllegalStateException("Input Stream already closed!");
        }
    }

    public void close() throws IOException {
		log.debug(">>> Entering close()");
        if (input != null) {
            try {
                input.close();
            } finally {
                input = null;
				log.debug("close(): input → {}", input);
            }
        }
		log.debug("<<< Exiting close()");
    }
}
