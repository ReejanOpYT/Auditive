package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eu5 extends dy0 {
    public String i;
    public ArrayList m;
    public int n;
    public boolean o;
    public /* synthetic */ Object p;
    public final /* synthetic */ fu5 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu5(fu5 fu5Var, dy0 dy0Var) {
        super(dy0Var);
        this.q = fu5Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.d(null, 0, false, this);
    }
}
