package defpackage;

import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lx5 {
    public final HashSet a = new HashSet();

    public final void a() {
        if (gl7.c == null) {
            gl7.c = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != gl7.c) {
            ed0.l("Must be called on the Main thread.");
            return;
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            throw g21.i(it);
        }
    }
}
