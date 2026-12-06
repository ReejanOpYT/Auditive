package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class he3 extends dy0 {
    public u51 i;
    public bm7 m;
    public LinkedHashMap n;
    public String o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ bm7 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he3(bm7 bm7Var, s20 s20Var) {
        super(s20Var);
        this.r = bm7Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.d(null, this);
    }
}
