package defpackage;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bc {
    public final xm a;
    public final qf2 b;
    public final dl6 c;
    public final sf2 d;
    public final r35 g;
    public final n35 i;
    public final n35 j;
    public final r35 k;
    public final r35 l;
    public final xb m;
    public final ga3 e = new ga3();
    public final v63 f = new v63(this);
    public final uc1 h = jq6.b(new qb(this, 0));

    public bc(gl6 gl6Var, xm xmVar, qf2 qf2Var, dl6 dl6Var, sf2 sf2Var) {
        this.a = xmVar;
        this.b = qf2Var;
        this.c = dl6Var;
        this.d = sf2Var;
        this.g = jm6.k(gl6Var);
        jq6.b(new qb(this, (byte) 1));
        this.i = new n35(Float.NaN);
        new ow(0);
        bq6.h().g();
        bv4.a.getClass();
        this.j = new n35(0.0f);
        this.k = jm6.k(null);
        this.l = jm6.k(new c04(qt1.i));
        this.m = new xb(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(tm4 tm4Var, zb zbVar, dy0 dy0Var) {
        sb sbVar;
        if (dy0Var instanceof sb) {
            sbVar = (sb) dy0Var;
            int i = sbVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                sbVar.n = i - Integer.MIN_VALUE;
            } else {
                sbVar = new sb(this, dy0Var);
            }
        } else {
            sbVar = new sb(this, dy0Var);
        }
        Object obj = sbVar.i;
        int i2 = sbVar.n;
        n35 n35Var = this.i;
        sf2 sf2Var = this.d;
        try {
            if (i2 == 0) {
                mt.R(obj);
                ga3 ga3Var = this.e;
                cy0 cy0Var = null;
                tb tbVar = new tb(this, zbVar, cy0Var, (byte) 0);
                sbVar.n = 1;
                ga3Var.getClass();
                Object objQ = oe.q(new iu(tm4Var, ga3Var, tbVar, cy0Var, (byte) 8), sbVar);
                vz0 vz0Var = vz0.i;
                if (objQ == vz0Var) {
                    return vz0Var;
                }
            } else {
                if (i2 != 1) {
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
            }
            Object objA = d().a(n35Var.k());
            if (objA != null && Math.abs(n35Var.k() - d().d(objA)) <= 0.5f && ((Boolean) sf2Var.invoke(objA)).booleanValue()) {
                g(objA);
            }
            return Unit.a;
        } catch (Throwable th) {
            Object objA2 = d().a(n35Var.k());
            if (objA2 == null || Math.abs(n35Var.k() - d().d(objA2)) > 0.5f || !((Boolean) sf2Var.invoke(objA2)).booleanValue()) {
                throw th;
            }
            g(objA2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(Object obj, tm4 tm4Var, jg2 jg2Var, dy0 dy0Var) {
        ub ubVar;
        if (dy0Var instanceof ub) {
            ubVar = (ub) dy0Var;
            int i = ubVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ubVar.n = i - Integer.MIN_VALUE;
            } else {
                ubVar = new ub(this, dy0Var);
            }
        } else {
            ubVar = new ub(this, dy0Var);
        }
        ub ubVar2 = ubVar;
        Object obj2 = ubVar2.i;
        int i2 = ubVar2.n;
        n35 n35Var = this.i;
        sf2 sf2Var = this.d;
        cy0 cy0Var = null;
        try {
            if (i2 == 0) {
                mt.R(obj2);
                if (d().a.containsKey(obj)) {
                    ga3 ga3Var = this.e;
                    try {
                        wb wbVar = new wb((Object) this, obj, (Object) jg2Var, cy0Var, (byte) 0);
                        ubVar2.n = 1;
                        ga3Var.getClass();
                        Object objQ = oe.q(new iu(tm4Var, ga3Var, wbVar, cy0Var, (byte) 8), ubVar2);
                        vz0 vz0Var = vz0.i;
                        if (objQ == vz0Var) {
                            return vz0Var;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cy0Var = null;
                        h(cy0Var);
                        Object objA = d().a(n35Var.k());
                        if (objA != null && Math.abs(n35Var.k() - d().d(objA)) <= 0.5f && ((Boolean) sf2Var.invoke(objA)).booleanValue()) {
                            g(objA);
                        }
                        throw th;
                    }
                } else {
                    g(obj);
                }
                return Unit.a;
            }
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mt.R(obj2);
            h(null);
            Object objA2 = d().a(n35Var.k());
            if (objA2 != null && Math.abs(n35Var.k() - d().d(objA2)) <= 0.5f && ((Boolean) sf2Var.invoke(objA2)).booleanValue()) {
                g(objA2);
            }
            return Unit.a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object c(float f, float f2, Object obj) {
        c04 c04VarD = d();
        float fD = c04VarD.d(obj);
        float fFloatValue = ((Number) this.b.b()).floatValue();
        if (fD != f && !Float.isNaN(fD)) {
            xm xmVar = this.a;
            if (fD < f) {
                if (f2 >= fFloatValue) {
                    Object objB = c04VarD.b(f, true);
                    objB.getClass();
                    return objB;
                }
                Object objB2 = c04VarD.b(f, true);
                objB2.getClass();
                if (f >= Math.abs(Math.abs(((Number) xmVar.invoke(Float.valueOf(Math.abs(c04VarD.d(objB2) - fD)))).floatValue()) + fD)) {
                    return objB2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objB3 = c04VarD.b(f, false);
                    objB3.getClass();
                    return objB3;
                }
                Object objB4 = c04VarD.b(f, false);
                objB4.getClass();
                float fAbs = Math.abs(fD - Math.abs(((Number) xmVar.invoke(Float.valueOf(Math.abs(fD - c04VarD.d(objB4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public final c04 d() {
        return (c04) this.l.getValue();
    }

    public final float e(float f) {
        Float fValueOf;
        n35 n35Var = this.i;
        float fK = (Float.isNaN(n35Var.k()) ? 0.0f : n35Var.k()) + f;
        float fC = d().c();
        Collection collectionValues = d().a.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        return zc1.l(fK, fC, fValueOf != null ? fValueOf.floatValue() : Float.NaN);
    }

    public final float f() {
        n35 n35Var = this.i;
        if (!Float.isNaN(n35Var.k())) {
            return n35Var.k();
        }
        ed0.l("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return 0.0f;
    }

    public final void g(Object obj) {
        this.g.setValue(obj);
    }

    public final void h(Object obj) {
        this.k.setValue(obj);
    }
}
