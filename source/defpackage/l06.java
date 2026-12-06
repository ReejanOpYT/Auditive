package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l06 implements cy0, wz0 {
    public static final AtomicReferenceFieldUpdater m = AtomicReferenceFieldUpdater.newUpdater(l06.class, Object.class, "result");
    public final cy0 i;
    private volatile Object result;

    public l06(cy0 cy0Var) {
        vz0 vz0Var = vz0.i;
        this.i = cy0Var;
        this.result = vz0Var;
    }

    @Override // defpackage.wz0
    public final wz0 getCallerFrame() {
        cy0 cy0Var = this.i;
        if (cy0Var instanceof wz0) {
            return (wz0) cy0Var;
        }
        return null;
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        return this.i.getContext();
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m;
        while (true) {
            Object obj2 = this.result;
            vz0 vz0Var = vz0.m;
            if (obj2 == vz0Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, vz0Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != vz0Var) {
                    }
                }
                return;
            }
            vz0 vz0Var2 = vz0.i;
            if (obj2 != vz0Var2) {
                ed0.l("Already resumed");
                return;
            }
            vz0 vz0Var3 = vz0.n;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, vz0Var2, vz0Var3)) {
                    this.i.resumeWith(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == vz0Var2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.i;
    }
}
