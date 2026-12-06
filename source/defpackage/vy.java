package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vy extends dy0 {
    public String i;
    public String m;
    public String n;
    public String o;
    public /* synthetic */ Object p;
    public final /* synthetic */ yy q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy(yy yyVar, dy0 dy0Var) {
        super(dy0Var);
        this.q = yyVar;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        Serializable serializableA = this.q.a(null, this);
        return serializableA == vz0.i ? serializableA : new ex5(serializableA);
    }
}
