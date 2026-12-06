package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bm {
    public static final am Companion = new am();
    public final ed1 a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public volatile boolean c = true;
    public volatile boolean d;

    public bm(ed1 ed1Var) {
        this.a = ed1Var;
    }
}
