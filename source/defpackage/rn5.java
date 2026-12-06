package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rn5 extends sb1 implements jr4 {
    public boolean n;
    public qf2 o;
    public sn5 q;
    public float r;
    public boolean p = true;
    public final qr4 s = new qr4(this, null);
    public final n35 t = new n35(0.0f);
    public final n35 u = new n35(0.0f);

    public rn5(boolean z, qf2 qf2Var, sn5 sn5Var, float f) {
        this.n = z;
        this.o = qf2Var;
        this.q = sn5Var;
        this.r = f;
    }

    @Override // defpackage.jr4
    public final long B(int i, long j) {
        if (!this.q.a.e() && this.p && i == 1 && Float.intBitsToFloat((int) (4294967295L & j)) < 0.0f) {
            return o0(j);
        }
        return 0L;
    }

    @Override // defpackage.jr4
    public final long b0(long j, long j2, int i) {
        if (this.q.a.e() || !this.p) {
            return 0L;
        }
        byte b = 1;
        if (i != 1) {
            return 0L;
        }
        long jO0 = o0(j2);
        ua3.Y(getCoroutineScope(), null, null, new on5(this, null, b), 3);
        return jO0;
    }

    @Override // defpackage.le4
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m0(dy0 dy0Var) {
        mn5 mn5Var;
        if (dy0Var instanceof mn5) {
            mn5Var = (mn5) dy0Var;
            int i = mn5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                mn5Var.n = i - Integer.MIN_VALUE;
            } else {
                mn5Var = new mn5(this, dy0Var);
            }
        } else {
            mn5Var = new mn5(this, dy0Var);
        }
        mn5 mn5Var2 = mn5Var;
        Object obj = mn5Var2.i;
        int i2 = mn5Var2.n;
        Unit unit = Unit.a;
        try {
            if (i2 == 0) {
                mt.R(obj);
                sn5 sn5Var = this.q;
                mn5Var2.n = 1;
                Object objA = uj.a(sn5Var.a, new Float(0.0f), null, null, mn5Var2, 14);
                vz0 vz0Var = vz0.i;
                if (objA != vz0Var) {
                    objA = unit;
                }
                if (objA == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
            }
            r0(0.0f);
            s0(0.0f);
            return unit;
        } catch (Throwable th) {
            r0(0.0f);
            s0(0.0f);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object n0(dy0 dy0Var) {
        nn5 nn5Var;
        if (dy0Var instanceof nn5) {
            nn5Var = (nn5) dy0Var;
            int i = nn5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nn5Var.n = i - Integer.MIN_VALUE;
            } else {
                nn5Var = new nn5(this, dy0Var);
            }
        } else {
            nn5Var = new nn5(this, dy0Var);
        }
        nn5 nn5Var2 = nn5Var;
        Object obj = nn5Var2.i;
        int i2 = nn5Var2.n;
        Unit unit = Unit.a;
        try {
            if (i2 == 0) {
                mt.R(obj);
                sn5 sn5Var = this.q;
                nn5Var2.n = 1;
                Object objA = uj.a(sn5Var.a, new Float(1.0f), null, null, nn5Var2, 14);
                vz0 vz0Var = vz0.i;
                if (objA != vz0Var) {
                    objA = unit;
                }
                if (objA == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
            }
            if (isAttached()) {
                r0(p0());
                s0(p0());
            }
            return unit;
        } catch (Throwable th) {
            if (!isAttached()) {
                throw th;
            }
            r0(p0());
            s0(p0());
            throw th;
        }
    }

    public final long o0(long j) {
        float fK;
        float fP0;
        if (this.n) {
            fK = 0.0f;
        } else {
            n35 n35Var = this.u;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) + n35Var.k();
            if (fIntBitsToFloat < 0.0f) {
                fIntBitsToFloat = 0.0f;
            }
            fK = fIntBitsToFloat - n35Var.k();
            r0(fIntBitsToFloat);
            if (n35Var.k() * 0.5f <= p0()) {
                fP0 = n35Var.k() * 0.5f;
            } else {
                float fL = zc1.l(Math.abs((n35Var.k() * 0.5f) / p0()) - 1.0f, 0.0f, 2.0f);
                fP0 = p0() + (p0() * (fL - (((float) Math.pow(fL, 2.0d)) / 4.0f)));
            }
            s0(fP0);
        }
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fK)) & 4294967295L);
    }

    @Override // defpackage.le4
    public final void onAttach() {
        j0(this.s);
        ua3.Y(getCoroutineScope(), null, null, new on5(this, null, (byte) 0), 3);
        s0(this.n ? p0() : 0.0f);
    }

    public final int p0() {
        return nb1.J(this).J.mo10roundToPx0680j_4(this.r);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q0(float f, dy0 dy0Var) {
        qn5 qn5Var;
        if (dy0Var instanceof qn5) {
            qn5Var = (qn5) dy0Var;
            int i = qn5Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                qn5Var.o = i - Integer.MIN_VALUE;
            } else {
                qn5Var = new qn5(this, dy0Var);
            }
        } else {
            qn5Var = new qn5(this, dy0Var);
        }
        Object obj = qn5Var.m;
        int i2 = qn5Var.o;
        if (i2 == 0) {
            mt.R(obj);
            if (this.n) {
                return new Float(0.0f);
            }
            n35 n35Var = this.u;
            if (n35Var.k() * 0.5f > p0()) {
                this.o.b();
            }
            if (n35Var.k() == 0.0f || f < 0.0f) {
                f = 0.0f;
            }
            qn5Var.i = f;
            qn5Var.o = 1;
            Object objM0 = m0(qn5Var);
            Object obj2 = vz0.i;
            if (objM0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f = qn5Var.i;
            mt.R(obj);
        }
        r0(0.0f);
        return new Float(f);
    }

    public final void r0(float f) {
        this.u.l(f);
    }

    public final void s0(float f) {
        this.t.l(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jr4
    public final Object u(long j, cy0 cy0Var) {
        pn5 pn5Var;
        if (cy0Var instanceof pn5) {
            pn5Var = (pn5) cy0Var;
            int i = pn5Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                pn5Var.n = i - Integer.MIN_VALUE;
            } else {
                pn5Var = new pn5(this, (dy0) cy0Var);
            }
        } else {
            pn5Var = new pn5(this, (dy0) cy0Var);
        }
        Object objQ0 = pn5Var.i;
        int i2 = pn5Var.n;
        if (i2 == 0) {
            mt.R(objQ0);
            float fC = in7.c(j);
            pn5Var.n = 1;
            objQ0 = q0(fC, pn5Var);
            Object obj = vz0.i;
            if (objQ0 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(objQ0);
        }
        return new in7(ek6.b(0.0f, ((Number) objQ0).floatValue()));
    }
}
