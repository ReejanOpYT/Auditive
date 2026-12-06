package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sg7 {
    public final String a;
    public final int b;
    public final short c;
    public int d;
    public String e;

    /* JADX WARN: Multi-variable type inference failed */
    public sg7(int i, int i2, int i3) {
        this.a = i != Integer.MIN_VALUE ? oj5.g(i, "/") : VideoStream.RESOLUTION_UNKNOWN;
        this.b = i2;
        this.c = i3;
        this.d = Integer.MIN_VALUE;
        this.e = VideoStream.RESOLUTION_UNKNOWN;
    }

    public final void a() {
        int i = this.d;
        this.d = i == Integer.MIN_VALUE ? this.b : i + this.c;
        this.e = this.a + this.d;
    }

    public final void b() {
        if (this.d != Integer.MIN_VALUE) {
            return;
        }
        ed0.l("generateNewId() must be called before retrieving ids.");
    }

    public sg7(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }
}
