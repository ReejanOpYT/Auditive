package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d81 implements z14 {
    public final /* synthetic */ byte i;
    public final la3 m;
    public final Enum n;
    public final Enum o;

    public /* synthetic */ d81(la3 la3Var, Enum r2, Enum r3, byte b) {
        this.i = b;
        this.m = la3Var;
        this.n = r2;
        this.o = r3;
    }

    @Override // defpackage.la3
    public final int b(int i) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.m.b(i);
    }

    @Override // defpackage.la3
    public final int c0(int i) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.m.c0(i);
    }

    @Override // defpackage.la3
    public final int p(int i) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.m.p(i);
    }

    @Override // defpackage.la3
    public final int r(int i) {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.m.r(i);
    }

    @Override // defpackage.z14
    public final a75 t(long j) {
        byte b = this.i;
        Enum r1 = this.n;
        Enum r2 = this.o;
        la3 la3Var = this.m;
        switch (b) {
            case 0:
                ra3 ra3Var = (ra3) r2;
                na3 na3Var = (na3) r1;
                na3 na3Var2 = na3.m;
                if (ra3Var == ra3.i) {
                    return new s62(na3Var == na3Var2 ? la3Var.r(dw0.g(j)) : la3Var.p(dw0.g(j)), dw0.c(j) ? dw0.g(j) : 32767, (byte) 0);
                }
                return new s62(dw0.d(j) ? dw0.h(j) : 32767, na3Var == na3Var2 ? la3Var.b(dw0.h(j)) : la3Var.c0(dw0.h(j)), (byte) 0);
            case 1:
                j24 j24Var = (j24) r2;
                i24 i24Var = (i24) r1;
                i24 i24Var2 = i24.m;
                if (j24Var == j24.i) {
                    return new s62(i24Var == i24Var2 ? la3Var.r(dw0.g(j)) : la3Var.p(dw0.g(j)), dw0.c(j) ? dw0.g(j) : 32767, (byte) 1);
                }
                return new s62(dw0.d(j) ? dw0.h(j) : 32767, i24Var == i24Var2 ? la3Var.b(dw0.h(j)) : la3Var.c0(dw0.h(j)), (byte) 1);
            default:
                ot4 ot4Var = (ot4) r2;
                nt4 nt4Var = (nt4) r1;
                nt4 nt4Var2 = nt4.m;
                if (ot4Var == ot4.i) {
                    return new s62(nt4Var == nt4Var2 ? la3Var.r(dw0.g(j)) : la3Var.p(dw0.g(j)), dw0.c(j) ? dw0.g(j) : 32767, (byte) 2);
                }
                return new s62(dw0.d(j) ? dw0.h(j) : 32767, nt4Var == nt4Var2 ? la3Var.b(dw0.h(j)) : la3Var.c0(dw0.h(j)), (byte) 2);
        }
    }

    @Override // defpackage.la3
    public final Object x() {
        switch (this.i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.m.x();
    }
}
