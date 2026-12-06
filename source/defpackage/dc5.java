package defpackage;

import android.media.metrics.LogSessionId;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dc5 {
    public static final dc5 b;
    public final cc5 a;

    static {
        b = nl7.a < 31 ? new dc5() : new dc5(cc5.b);
    }

    public dc5() {
        l5.j(nl7.a < 31);
        this.a = null;
    }

    public dc5(LogSessionId logSessionId) {
        this(new cc5(logSessionId));
    }

    public dc5(cc5 cc5Var) {
        this.a = cc5Var;
    }
}
