package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t60 extends dy0 {
    public Context i;
    public String m;
    public String n;
    public String o;
    public boolean p;
    public boolean q;
    public /* synthetic */ Object r;
    public final /* synthetic */ v60 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t60(v60 v60Var, dy0 dy0Var) {
        super(dy0Var);
        this.s = v60Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.f(null, null, null, false, this);
    }
}
