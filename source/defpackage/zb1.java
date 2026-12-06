package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zb1 implements zr1 {
    @Override // defpackage.zr1
    public final void a(bs1 bs1Var) {
        bs1Var.d(0, ((xo) bs1Var.f).e(), VideoStream.RESOLUTION_UNKNOWN);
    }

    public final boolean equals(Object obj) {
        return obj instanceof zb1;
    }

    public final int hashCode() {
        return dt5.a(zb1.class).hashCode();
    }

    public final String toString() {
        return "DeleteAllCommand()";
    }
}
