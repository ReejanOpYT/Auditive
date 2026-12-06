package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qp6 implements e72 {
    public final up6 a;
    public final i51 b;
    public final il c;
    public final ie1 d = t46.b;

    public qp6(up6 up6Var, i51 i51Var, il ilVar) {
        this.a = up6Var;
        this.b = i51Var;
        this.c = ilVar;
    }

    @Override // defpackage.e72
    public Object a(l46 l46Var, float f, cy0 cy0Var) {
        return c(l46Var, f, kh7.W, (dy0) cy0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(l46 l46Var, float f, sf2 sf2Var, dy0 dy0Var) throws Throwable {
        lp6 lp6Var;
        sf2 sf2Var2;
        if (dy0Var instanceof lp6) {
            lp6Var = (lp6) dy0Var;
            int i = lp6Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                lp6Var.o = i - Integer.MIN_VALUE;
            } else {
                lp6Var = new lp6(this, dy0Var);
            }
        } else {
            lp6Var = new lp6(this, dy0Var);
        }
        Object objX0 = lp6Var.m;
        int i2 = lp6Var.o;
        if (i2 == 0) {
            mt.R(objX0);
            np6 np6Var = new np6(this, f, sf2Var, l46Var, null);
            lp6Var.i = sf2Var;
            lp6Var.o = 1;
            objX0 = ua3.x0(this.d, np6Var, lp6Var);
            vz0 vz0Var = vz0.i;
            if (objX0 == vz0Var) {
                return vz0Var;
            }
            sf2Var2 = sf2Var;
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sf2Var2 = lp6Var.i;
            mt.R(objX0);
        }
        fl flVar = (fl) objX0;
        sf2Var2.invoke(new Float(0.0f));
        return flVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(l46 l46Var, float f, sf2 sf2Var, dy0 dy0Var) throws Throwable {
        op6 op6Var;
        if (dy0Var instanceof op6) {
            op6Var = (op6) dy0Var;
            int i = op6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                op6Var.n = i - Integer.MIN_VALUE;
            } else {
                op6Var = new op6(this, dy0Var);
            }
        } else {
            op6Var = new op6(this, dy0Var);
        }
        Object objB = op6Var.i;
        int i2 = op6Var.n;
        if (i2 == 0) {
            mt.R(objB);
            op6Var.n = 1;
            objB = b(l46Var, f, sf2Var, op6Var);
            Object obj = vz0.i;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objB);
        }
        fl flVar = (fl) objB;
        return new Float(flVar.a.floatValue() != 0.0f ? ((Number) flVar.b.a()).floatValue() : 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(l46 l46Var, float f, float f2, mp6 mp6Var, dy0 dy0Var) {
        pp6 pp6Var;
        if (dy0Var instanceof pp6) {
            pp6Var = (pp6) dy0Var;
            int i = pp6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pp6Var.n = i - Integer.MIN_VALUE;
            } else {
                pp6Var = new pp6(this, dy0Var);
            }
        } else {
            pp6Var = new pp6(this, dy0Var);
        }
        pp6 pp6Var2 = pp6Var;
        Object objC = pp6Var2.i;
        int i2 = pp6Var2.n;
        if (i2 == 0) {
            mt.R(objC);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return j90.a(f, f2, 28);
            }
            pp6Var2.n = 1;
            i51 i51Var = this.b;
            objC = (Math.abs(d18.q(i51Var, 0.0f, f2)) >= Math.abs(f) ? new az5(i51Var) : new dx6((Object) this.c, (byte) 3)).C(l46Var, new Float(f), new Float(f2), mp6Var, pp6Var2);
            vz0 vz0Var = vz0.i;
            if (objC == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objC);
        }
        return ((fl) objC).b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qp6)) {
            return false;
        }
        qp6 qp6Var = (qp6) obj;
        return ua3.m(qp6Var.c, this.c) && ua3.m(qp6Var.b, this.b) && qp6Var.a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + (this.c.hashCode() * 31)) * 31);
    }
}
