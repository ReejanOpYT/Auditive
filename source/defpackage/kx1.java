package defpackage;

import java.io.IOException;
import java.io.InputStream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kx1 extends gx1 {
    public kx1(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.i.mark(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
        } else {
            ed0.j("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void e(long j) throws IOException {
        int i = this.m;
        if (i > j) {
            this.m = 0;
            this.i.reset();
        } else {
            j -= (long) i;
        }
        c((int) j);
    }

    public kx1(byte[] bArr) {
        super(bArr);
        this.i.mark(ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
    }
}
