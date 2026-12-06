package defpackage;

import androidx.media3.decoder.ffmpeg.a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hm6 extends r51 {
    public final a q;
    public ByteBuffer r;

    public hm6(a aVar) {
        this.q = aVar;
    }

    @Override // defpackage.r51
    public final void o() {
        this.m = 0;
        this.n = 0L;
        this.o = 0;
        this.p = false;
        ByteBuffer byteBuffer = this.r;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    @Override // defpackage.r51
    public final void p() {
        this.q.a.l(this);
    }
}
