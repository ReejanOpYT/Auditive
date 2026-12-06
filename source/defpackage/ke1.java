package defpackage;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ke1 extends dy0 {
    public ComponentName i;
    public Context m;
    public short n;
    public /* synthetic */ Object o;
    public final /* synthetic */ ne1 p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke1(ne1 ne1Var, dy0 dy0Var) {
        super(dy0Var);
        this.p = ne1Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.o = obj;
        this.q |= Integer.MIN_VALUE;
        return this.p.a(null, 0L, this);
    }
}
