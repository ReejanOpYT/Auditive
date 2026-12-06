package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kx5 extends jc3 {
    public final me0 p;

    public kx5(me0 me0Var) {
        this.p = me0Var;
    }

    @Override // defpackage.jc3
    public final boolean m() {
        return false;
    }

    @Override // defpackage.jc3
    public final void n(Throwable th) {
        this.p.resumeWith(Unit.a);
    }
}
