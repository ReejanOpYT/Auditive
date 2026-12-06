package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q11 extends dy0 {
    public s11 i;
    public String m;
    public Iterator n;
    public /* synthetic */ Object o;
    public final /* synthetic */ r11 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q11(r11 r11Var, dy0 dy0Var) {
        super(dy0Var);
        this.p = r11Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.q(null, null, this);
    }
}
