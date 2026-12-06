package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fq5 extends dy0 {
    public gq5 i;
    public b30 m;
    public t13 n;
    public bw1 o;
    public Bitmap p;
    public /* synthetic */ Object q;
    public final /* synthetic */ gq5 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq5(gq5 gq5Var, dy0 dy0Var) {
        super(dy0Var);
        this.r = gq5Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.b(null, 0, this);
    }
}
