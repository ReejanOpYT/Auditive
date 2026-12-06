package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xv0 implements fa6 {
    public final AtomicReference a;

    public xv0(fa6 fa6Var) {
        this.a = new AtomicReference(fa6Var);
    }

    @Override // defpackage.fa6
    public final Iterator iterator() {
        fa6 fa6Var = (fa6) this.a.getAndSet(null);
        if (fa6Var != null) {
            return fa6Var.iterator();
        }
        ed0.l("This sequence can be consumed only once.");
        return null;
    }
}
