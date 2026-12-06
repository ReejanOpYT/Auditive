package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aa6 extends k76 {
    public final /* synthetic */ AtomicReferenceArray r;

    public aa6(long j, aa6 aa6Var, int i) {
        super(j, aa6Var, i);
        this.r = new AtomicReferenceArray(z96.f);
    }

    @Override // defpackage.k76
    public final int g() {
        return z96.f;
    }

    @Override // defpackage.k76
    public final void h(int i, lz0 lz0Var) {
        this.r.set(i, z96.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.o + ", hashCode=" + hashCode() + ']';
    }
}
