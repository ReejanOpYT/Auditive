package org.jsoup.internal;

import defpackage.gc2;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.jsoup.helper.Validate;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
class SimpleBufferedInput extends FilterInputStream {
    static final SoftPool<byte[]> BufferPool = new SoftPool<>(new d());
    static final int BufferSize = 8192;
    private int bufLength;
    private int bufMark;
    private int bufPos;
    private byte[] byteBuf;
    private int capRemaining;
    private boolean inReadFully;

    public SimpleBufferedInput(InputStream inputStream) {
        super(inputStream);
        this.capRemaining = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        this.bufMark = -1;
        this.inReadFully = false;
        if (inputStream == null) {
            this.inReadFully = true;
        }
    }

    private void compact() {
        int i;
        byte[] bArr = this.byteBuf;
        if (bArr == null || (i = this.bufPos) == 0) {
            return;
        }
        int i2 = this.bufMark;
        if (i2 >= 0) {
            i = i2;
        }
        if (i <= 0) {
            return;
        }
        int i3 = this.bufLength - i;
        if (i3 > 0) {
            System.arraycopy(bArr, i, bArr, 0, i3);
        }
        this.bufLength = i3;
        this.bufPos -= i;
        int i4 = this.bufMark;
        if (i4 >= 0) {
            this.bufMark = i4 - i;
        }
    }

    private void fill() throws IOException {
        int iMin;
        if (this.inReadFully) {
            return;
        }
        if (this.byteBuf == null) {
            this.byteBuf = BufferPool.borrow();
        }
        compact();
        int i = this.bufPos;
        this.bufLength = i;
        int iMin2 = Math.min(this.byteBuf.length - i, this.capRemaining);
        if (iMin2 <= 0) {
            return;
        }
        int i2 = ((FilterInputStream) this).in.read(this.byteBuf, this.bufPos, iMin2);
        if (i2 > 0) {
            this.bufLength = this.bufPos + i2;
            this.capRemaining -= i2;
            while (this.byteBuf.length - this.bufLength > 0 && this.capRemaining > 0) {
                try {
                    if (((FilterInputStream) this).in.available() < 1 || (iMin = Math.min(this.byteBuf.length - this.bufLength, this.capRemaining)) <= 0 || (i2 = ((FilterInputStream) this).in.read(this.byteBuf, this.bufLength, iMin)) <= 0) {
                        break;
                    }
                    this.bufLength += i2;
                    this.capRemaining -= i2;
                } catch (IOException unused) {
                }
            }
        }
        if (i2 == -1) {
            this.inReadFully = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$static$0() {
        return new byte[8192];
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i = this.byteBuf != null ? this.bufLength - this.bufPos : 0;
        if (i > 0) {
            return i;
        }
        if (this.inReadFully) {
            return 0;
        }
        return ((FilterInputStream) this).in.available();
    }

    public boolean baseReadFully() {
        return this.inReadFully;
    }

    public void capRemaining(int i) {
        this.capRemaining = Math.max(0, i);
    }

    public void clearMark() {
        this.bufMark = -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (((FilterInputStream) this).in != null) {
            super.close();
        }
        byte[] bArr = this.byteBuf;
        if (bArr == null) {
            return;
        }
        BufferPool.release(bArr);
        this.byteBuf = null;
    }

    public byte[] getBuf() {
        Validate.notNull(this.byteBuf);
        return this.byteBuf;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        Validate.notNull(bArr);
        if (i < 0 || i2 < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.bufLength - this.bufPos;
        if (i3 <= 0) {
            fill();
            i3 = this.bufLength - this.bufPos;
        }
        int iMin = Math.min(i3, i2);
        if (iMin <= 0) {
            return -1;
        }
        System.arraycopy(getBuf(), this.bufPos, bArr, i, iMin);
        this.bufPos += iMin;
        return iMin;
    }

    public void resetFullyRead() {
        if (((FilterInputStream) this).in != null) {
            this.inReadFully = false;
        }
    }

    public void rewindToMark() throws IOException {
        int i = this.bufMark;
        if (i >= 0) {
            this.bufPos = i;
        } else {
            gc2.k("Resetting to invalid mark");
        }
    }

    public void setMark() {
        this.bufMark = this.bufPos;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.bufPos >= this.bufLength) {
            fill();
            if (this.bufPos >= this.bufLength) {
                return -1;
            }
        }
        byte[] buf = getBuf();
        int i = this.bufPos;
        this.bufPos = i + 1;
        return buf[i] & 255;
    }
}
