package defpackage;

import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gz4 {
    public final int a;
    public final int b;

    public /* synthetic */ gz4(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public void a(zk0 zk0Var, uq uqVar, no6 no6Var, lu5 lu5Var, hz4 hz4Var) {
        no6Var.a(zk0Var.e(0));
    }

    public yg2 b(zk0 zk0Var) {
        return null;
    }

    public final String toString() {
        String strC = dt5.a(getClass()).c();
        return strC == null ? VideoStream.RESOLUTION_UNKNOWN : strC;
    }

    public gz4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
