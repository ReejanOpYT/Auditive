package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ef1 extends dy0 {
    public int i;
    public int m;
    public int n;
    public an4 o;
    public Object p;
    public ArrayList q;
    public /* synthetic */ Object r;
    public final /* synthetic */ if1 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef1(if1 if1Var, dy0 dy0Var) {
        super(dy0Var);
        this.s = if1Var;
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.e(0, this);
    }
}
