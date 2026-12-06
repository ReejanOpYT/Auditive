package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rw6 {
    public final uw6 a;
    public zi3 b;
    public final pw6 c;
    public final pw6 d;
    public final pw6 e;

    /* JADX WARN: Type inference failed for: r2v1, types: [pw6] */
    /* JADX WARN: Type inference failed for: r2v2, types: [pw6] */
    /* JADX WARN: Type inference failed for: r2v3, types: [pw6] */
    public rw6(uw6 uw6Var) {
        this.a = uw6Var;
        final byte b = 0;
        this.c = new gg2(this) { // from class: pw6
            public final /* synthetic */ rw6 m;

            {
                this.m = this;
            }

            @Override // defpackage.gg2
            public final Object invoke(Object obj, Object obj2) {
                byte b2 = b;
                Unit unit = Unit.a;
                rw6 rw6Var = this.m;
                switch (b2) {
                    case 0:
                        uw6 uw6Var2 = rw6Var.a;
                        ki3 ki3Var = (ki3) obj;
                        zi3 zi3Var = ki3Var.S;
                        if (zi3Var == null) {
                            zi3Var = new zi3(ki3Var, uw6Var2);
                            ki3Var.S = zi3Var;
                        }
                        rw6Var.b = zi3Var;
                        rw6Var.a().h();
                        zi3 zi3VarA = rw6Var.a();
                        if (zi3VarA.n != uw6Var2) {
                            zi3VarA.n = uw6Var2;
                            zi3VarA.j(false);
                            ki3.X(zi3VarA.i, false, 7);
                        }
                        break;
                    case 1:
                        rw6Var.a().m = (ot0) obj2;
                        break;
                    default:
                        zi3 zi3VarA2 = rw6Var.a();
                        ((ki3) obj).e0(new vi3(zi3VarA2, (gg2) obj2, zi3VarA2.A));
                        break;
                }
                return unit;
            }
        };
        final byte b2 = 1;
        this.d = new gg2(this) { // from class: pw6
            public final /* synthetic */ rw6 m;

            {
                this.m = this;
            }

            @Override // defpackage.gg2
            public final Object invoke(Object obj, Object obj2) {
                byte b3 = b2;
                Unit unit = Unit.a;
                rw6 rw6Var = this.m;
                switch (b3) {
                    case 0:
                        uw6 uw6Var2 = rw6Var.a;
                        ki3 ki3Var = (ki3) obj;
                        zi3 zi3Var = ki3Var.S;
                        if (zi3Var == null) {
                            zi3Var = new zi3(ki3Var, uw6Var2);
                            ki3Var.S = zi3Var;
                        }
                        rw6Var.b = zi3Var;
                        rw6Var.a().h();
                        zi3 zi3VarA = rw6Var.a();
                        if (zi3VarA.n != uw6Var2) {
                            zi3VarA.n = uw6Var2;
                            zi3VarA.j(false);
                            ki3.X(zi3VarA.i, false, 7);
                        }
                        break;
                    case 1:
                        rw6Var.a().m = (ot0) obj2;
                        break;
                    default:
                        zi3 zi3VarA2 = rw6Var.a();
                        ((ki3) obj).e0(new vi3(zi3VarA2, (gg2) obj2, zi3VarA2.A));
                        break;
                }
                return unit;
            }
        };
        final byte b3 = 2;
        this.e = new gg2(this) { // from class: pw6
            public final /* synthetic */ rw6 m;

            {
                this.m = this;
            }

            @Override // defpackage.gg2
            public final Object invoke(Object obj, Object obj2) {
                byte b4 = b3;
                Unit unit = Unit.a;
                rw6 rw6Var = this.m;
                switch (b4) {
                    case 0:
                        uw6 uw6Var2 = rw6Var.a;
                        ki3 ki3Var = (ki3) obj;
                        zi3 zi3Var = ki3Var.S;
                        if (zi3Var == null) {
                            zi3Var = new zi3(ki3Var, uw6Var2);
                            ki3Var.S = zi3Var;
                        }
                        rw6Var.b = zi3Var;
                        rw6Var.a().h();
                        zi3 zi3VarA = rw6Var.a();
                        if (zi3VarA.n != uw6Var2) {
                            zi3VarA.n = uw6Var2;
                            zi3VarA.j(false);
                            ki3.X(zi3VarA.i, false, 7);
                        }
                        break;
                    case 1:
                        rw6Var.a().m = (ot0) obj2;
                        break;
                    default:
                        zi3 zi3VarA2 = rw6Var.a();
                        ((ki3) obj).e0(new vi3(zi3VarA2, (gg2) obj2, zi3VarA2.A));
                        break;
                }
                return unit;
            }
        };
    }

    public final zi3 a() {
        zi3 zi3Var = this.b;
        if (zi3Var != null) {
            return zi3Var;
        }
        ed0.j("SubcomposeLayoutState is not attached to SubcomposeLayout");
        return null;
    }
}
