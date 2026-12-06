package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ll2 extends dy0 {
    public String i;
    public Object m;
    public Object n;
    public Object o;
    public Serializable p;
    public Serializable q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ ol2 t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll2(ol2 ol2Var, dy0 dy0Var) {
        super(dy0Var);
        this.t = ol2Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Integer.MIN_VALUE;
        return this.t.b(null, this);
    }
}
