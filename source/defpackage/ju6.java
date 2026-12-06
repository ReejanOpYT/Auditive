package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ju6 extends x2 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.x2
    public final boolean a(w2 w2Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(ua3.K);
        return true;
    }

    @Override // defpackage.x2
    public final cy0[] b(w2 w2Var) {
        this.a.set(null);
        return f18.b;
    }
}
