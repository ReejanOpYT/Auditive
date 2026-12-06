package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n32 implements gg2 {
    public final /* synthetic */ byte i = 2;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ hg2 o;
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n32(int i, gg2 gg2Var, yq0 yq0Var, gg2 gg2Var2, gg2 gg2Var3, bs7 bs7Var, gg2 gg2Var4, int i2) {
        this.p = i;
        this.m = gg2Var;
        this.q = yq0Var;
        this.r = gg2Var2;
        this.s = gg2Var3;
        this.n = bs7Var;
        this.o = gg2Var4;
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.i;
        Unit unit = Unit.a;
        hg2 hg2Var = this.o;
        Object obj3 = this.n;
        Object obj4 = this.s;
        Object obj5 = this.r;
        Object obj6 = this.q;
        Object obj7 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                be1.k((String) obj7, (String) obj6, (String) obj5, (y13) obj4, (qf2) obj3, (qf2) hg2Var, (ct0) obj, be1.t0(1), this.p);
                break;
            case 1:
                ((Integer) obj2).getClass();
                y91.j((ut2) obj6, (String) obj7, (Integer) obj5, (qf2) obj3, (qf2) hg2Var, (qf2) obj4, (ct0) obj, be1.t0(1), this.p);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT0 = be1.t0(1);
                y81.q(this.p, (gg2) obj7, (yq0) obj6, (gg2) obj5, (gg2) obj4, (bs7) obj3, (gg2) hg2Var, (ct0) obj, iT0);
                break;
        }
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n32(ut2 ut2Var, String str, Integer num, qf2 qf2Var, qf2 qf2Var2, qf2 qf2Var3, int i, int i2) {
        this.q = ut2Var;
        this.m = str;
        this.r = num;
        this.n = qf2Var;
        this.o = qf2Var2;
        this.s = qf2Var3;
        this.p = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n32(String str, String str2, String str3, y13 y13Var, qf2 qf2Var, qf2 qf2Var2, int i, int i2) {
        this.m = str;
        this.q = str2;
        this.r = str3;
        this.s = y13Var;
        this.n = qf2Var;
        this.o = qf2Var2;
        this.p = i2;
    }
}
