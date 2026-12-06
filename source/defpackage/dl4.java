package defpackage;

import com.auditive.app.data.lyrics.k;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dl4 extends dy0 {
    public String i;
    public String m;
    public int n;
    public /* synthetic */ Object o;
    public final /* synthetic */ k p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl4(k kVar, dy0 dy0Var) {
        super(dy0Var);
        this.p = kVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.a(0, this, null, null);
    }
}
