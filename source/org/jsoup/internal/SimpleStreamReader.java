package org.jsoup.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.jsoup.helper.Validate;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class SimpleStreamReader extends Reader {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private ByteBuffer byteBuf;
    private final CharsetDecoder decoder;
    private final InputStream in;

    public SimpleStreamReader(InputStream inputStream, Charset charset) {
        this.in = inputStream;
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.decoder = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(SimpleBufferedInput.BufferPool.borrow());
        this.byteBuf = byteBufferWrap;
        byteBufferWrap.flip();
    }

    private int bufferUp() {
        this.byteBuf.compact();
        try {
            int iPosition = this.byteBuf.position();
            int i = this.in.read(this.byteBuf.array(), this.byteBuf.arrayOffset() + iPosition, this.byteBuf.limit() - iPosition);
            if (i < 0) {
                this.byteBuf.flip();
                return i;
            }
            if (i == 0) {
                throw new IOException("Underlying input stream returned zero bytes");
            }
            this.byteBuf.position(iPosition + i);
            this.byteBuf.flip();
            return this.byteBuf.remaining();
        } catch (Throwable th) {
            this.byteBuf.flip();
            throw th;
        }
    }

    private boolean hasAvailableBytes() {
        try {
            return this.in.available() > 0;
        } catch (IOException unused) {
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ByteBuffer byteBuffer = this.byteBuf;
        if (byteBuffer == null) {
            return;
        }
        SimpleBufferedInput.BufferPool.release(byteBuffer.array());
        this.byteBuf = null;
        this.in.close();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws CharacterCodingException {
        Validate.notNull(this.byteBuf);
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr, i, i2);
        if (charBufferWrap.position() != 0) {
            charBufferWrap = charBufferWrap.slice();
        }
        boolean z = false;
        while (true) {
            CoderResult coderResultDecode = this.decoder.decode(this.byteBuf, charBufferWrap, z);
            if (coderResultDecode.isUnderflow()) {
                if (!z && charBufferWrap.hasRemaining() && (charBufferWrap.position() <= 0 || hasAvailableBytes())) {
                    if (bufferUp() < 0) {
                        if (charBufferWrap.position() == 0 && !this.byteBuf.hasRemaining()) {
                            z = true;
                            break;
                        }
                        z = true;
                    } else {
                        continue;
                    }
                } else {
                    break;
                }
            } else {
                if (coderResultDecode.isOverflow()) {
                    break;
                }
                coderResultDecode.throwException();
            }
        }
        if (z) {
            this.decoder.reset();
        }
        if (charBufferWrap.position() == 0) {
            return z ? -1 : 0;
        }
        return charBufferWrap.position();
    }
}
