package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ym2 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;

    public /* synthetic */ ym2(sf2 sf2Var, byte b) {
        this.i = b;
        this.m = sf2Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        long j;
        switch (this.i) {
            case 0:
                aq6 aq6Var = (aq6) obj;
                synchronized (bq6.c) {
                    j = bq6.e;
                    bq6.e = 1 + j;
                }
                return new qp5(j, aq6Var, this.m);
            case 1:
                return this.m.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
            default:
                this.m.invoke(Long.valueOf(((Number) obj).longValue()));
                return Unit.a;
        }
    }
}
