package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class re1 extends dy0 {
    public bl4 i;
    public Map m;
    public an4 n;
    public bl4 o;
    public String p;
    public long q;
    public /* synthetic */ Object r;
    public final /* synthetic */ te1 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re1(te1 te1Var, cy0 cy0Var) {
        super(cy0Var);
        this.s = te1Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.c(null, null, this);
    }
}
