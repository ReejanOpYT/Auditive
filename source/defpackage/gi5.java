package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gi5 extends dy0 {
    public Object i;
    public Serializable m;
    public boolean n;
    public /* synthetic */ Object o;
    public final /* synthetic */ ii5 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi5(ii5 ii5Var, dy0 dy0Var) {
        super(dy0Var);
        this.p = ii5Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.g(null, null, this);
    }
}
