package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class j17 extends dy0 {
    public xa0 i;
    public ev4 m;
    public Object n;
    public ByteBuffer o;
    public int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ l17 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j17(l17 l17Var, dy0 dy0Var) {
        super(dy0Var);
        this.s = l17Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.n(null, this);
    }
}
