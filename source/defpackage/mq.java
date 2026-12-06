package defpackage;

import com.auditive.app.data.lyrics.d;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mq extends dy0 {
    public String i;
    public String m;
    public Integer n;
    public /* synthetic */ Object o;
    public final /* synthetic */ d p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq(d dVar, dy0 dy0Var) {
        super(dy0Var);
        this.p = dVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.e(null, null, null, this);
    }
}
