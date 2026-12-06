package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zk2 extends dy0 {
    public Iterator i;
    public /* synthetic */ Object m;
    public final /* synthetic */ bl2 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk2(bl2 bl2Var, dy0 dy0Var) {
        super(dy0Var);
        this.n = bl2Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.d(null, null, this);
    }
}
