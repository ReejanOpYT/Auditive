package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f86 implements sf2 {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ String m;
    public final /* synthetic */ fk6 n;

    public f86(boolean z, String str, fk6 fk6Var) {
        this.i = z;
        this.m = str;
        this.n = fk6Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        s96 s96Var = (s96) obj;
        s96Var.getClass();
        q96.i(s96Var, 1);
        q96.j(s96Var, this.i);
        q96.d(s96Var, this.m + ": " + this.n.a);
        return Unit.a;
    }
}
