package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hn6 extends ig3 implements sf2 {
    public final /* synthetic */ long m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;
    public final /* synthetic */ f24 p;
    public final /* synthetic */ a75 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn6(in6 in6Var, long j, int i, int i2, f24 f24Var, a75 a75Var) {
        super(1);
        this.m = j;
        this.n = i;
        this.o = i2;
        this.p = f24Var;
        this.q = a75Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        z65 z65Var = (z65) obj;
        long j = (((long) this.n) << 32) | (((long) this.o) & 4294967295L);
        th3 layoutDirection = this.p.getLayoutDirection();
        long j2 = this.m;
        float f = (((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f2 = (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        float f3 = layoutDirection == th3.i ? -1.0f : (-1.0f) * (-1.0f);
        float f4 = (1.0f - 1.0f) * f2;
        int iRound = Math.round((f3 + 1.0f) * f);
        z65.h(z65Var, this.q, (((long) Math.round(f4)) & 4294967295L) | (((long) iRound) << 32));
        return Unit.a;
    }
}
