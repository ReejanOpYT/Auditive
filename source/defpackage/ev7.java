package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ev7 extends le4 implements ci3 {
    public he1 i;
    public gg2 m;

    @Override // defpackage.ci3
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final e24 mo20measure3p2s80s(final f24 f24Var, z14 z14Var, long j) {
        final a75 a75VarT = z14Var.t(fw0.a(this.i != he1.i ? 0 : dw0.j(j), dw0.h(j), this.i == he1.m ? dw0.i(j) : 0, dw0.g(j)));
        final int iM = zc1.m(a75VarT.i, dw0.j(j), dw0.h(j));
        final int iM2 = zc1.m(a75VarT.m, dw0.i(j), dw0.g(j));
        return f24Var.y(iM, iM2, qt1.i, new sf2() { // from class: dv7
            @Override // defpackage.sf2
            public final Object invoke(Object obj) {
                gg2 gg2Var = this.i.m;
                a75 a75Var = a75VarT;
                z65.h((z65) obj, a75Var, ((c83) gg2Var.invoke(new j83((((long) (iM - a75Var.i)) << 32) | (((long) (iM2 - a75Var.m)) & 4294967295L)), f24Var.getLayoutDirection())).a);
                return Unit.a;
            }
        });
    }
}
