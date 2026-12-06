package defpackage;

import android.view.ViewTreeObserver;
import java.lang.reflect.Method;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f56 {
    public z46 a;
    public pf b;
    public e72 c;
    public pz4 d;
    public boolean e;
    public mr4 f;
    public final y46 g;
    public final w46 h;
    public boolean i;
    public byte j = 1;
    public l46 k = t46.a;
    public final d56 l = new d56(this);
    public final ch5 m = new ch5(this, 14);

    public f56(z46 z46Var, pf pfVar, e72 e72Var, pz4 pz4Var, boolean z, mr4 mr4Var, y46 y46Var, w46 w46Var) {
        this.a = z46Var;
        this.b = pfVar;
        this.c = e72Var;
        this.d = pz4Var;
        this.e = z;
        this.f = mr4Var;
        this.g = y46Var;
        this.h = w46Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, dy0 dy0Var) throws Throwable {
        b56 b56Var;
        f56 f56Var;
        Throwable th;
        zs5 zs5Var;
        if (dy0Var instanceof b56) {
            b56Var = (b56) dy0Var;
            int i = b56Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                b56Var.o = i - Integer.MIN_VALUE;
            } else {
                b56Var = new b56(this, dy0Var);
            }
        } else {
            b56Var = new b56(this, dy0Var);
        }
        Object obj = b56Var.m;
        int i2 = b56Var.o;
        if (i2 != 0) {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zs5Var = b56Var.i;
            try {
                mt.R(obj);
                f56Var = this;
                f56Var.i = false;
                return new in7(zs5Var.i);
            } catch (Throwable th2) {
                th = th2;
                f56Var = this;
                f56Var.i = false;
                throw th;
            }
        }
        mt.R(obj);
        zs5 zs5Var2 = new zs5();
        zs5Var2.i = j;
        this.i = true;
        try {
            tm4 tm4Var = tm4.i;
            f56Var = this;
            try {
                c56 c56Var = new c56(f56Var, zs5Var2, j, null);
                b56Var.i = zs5Var2;
                b56Var.o = 1;
                Object objG = f56Var.g(tm4Var, c56Var, b56Var);
                vz0 vz0Var = vz0.i;
                if (objG == vz0Var) {
                    return vz0Var;
                }
                zs5Var = zs5Var2;
                f56Var.i = false;
                return new in7(zs5Var.i);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                f56Var.i = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            f56Var = this;
        }
    }

    public final boolean b() {
        pf pfVar;
        return this.a.d() || this.a.b() || ((pfVar = this.b) != null && pfVar.e());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:21:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    public final Object c(long j, boolean z, uy6 uy6Var) {
        int i;
        long jA;
        pf pfVar;
        vz0 vz0Var;
        Object objInvokeSuspend;
        Unit unit = Unit.a;
        if (z) {
            e72 e72Var = this.c;
            r46 r46Var = t46.a;
            if (!(e72Var instanceof p71)) {
                if (this.d == pz4.m) {
                    i = 1;
                } else {
                    i = 2;
                }
                jA = in7.a(j, i, 0.0f, 0.0f);
                e56 e56Var = new e56(this, null);
                pfVar = this.b;
                vz0Var = vz0.i;
                if (pfVar == null && b()) {
                    Object objB = pfVar.b(jA, e56Var, uy6Var);
                    if (objB == vz0Var) {
                        return objB;
                    }
                } else {
                    e56 e56Var2 = new e56(this, uy6Var);
                    e56Var2.n = jA;
                    objInvokeSuspend = e56Var2.invokeSuspend(unit);
                    if (objInvokeSuspend == vz0Var) {
                        return objInvokeSuspend;
                    }
                }
            }
        } else {
            if (this.d == pz4.m) {
                i = 1;
            } else {
                i = 2;
            }
            jA = in7.a(j, i, 0.0f, 0.0f);
            e56 e56Var3 = new e56(this, null);
            pfVar = this.b;
            vz0Var = vz0.i;
            if (pfVar == null) {
                e56 e56Var4 = new e56(this, uy6Var);
                e56Var4.n = jA;
                objInvokeSuspend = e56Var4.invokeSuspend(unit);
                if (objInvokeSuspend == vz0Var) {
                    return objInvokeSuspend;
                }
            } else {
                e56 e56Var5 = new e56(this, uy6Var);
                e56Var5.n = jA;
                objInvokeSuspend = e56Var5.invokeSuspend(unit);
                if (objInvokeSuspend == vz0Var) {
                    return objInvokeSuspend;
                }
            }
        }
        return unit;
    }

    public final long d(l46 l46Var, long j, int i) {
        qr4 qr4Var = this.f.a;
        qr4 qr4VarK0 = qr4Var != null ? qr4Var.k0() : null;
        long jB = qr4VarK0 != null ? qr4VarK0.B(i, j) : 0L;
        long jD = pv4.d(j, jB);
        long jF = f(i(l46Var.a(h(f(this.d == pz4.m ? pv4.a(jD, 0.0f, 1) : pv4.a(jD, 0.0f, 2))))));
        y46 y46Var = this.g;
        if (y46Var.isAttached()) {
            ViewTreeObserver viewTreeObserver = ((ae) nb1.K(y46Var)).getViewTreeObserver();
            try {
                Method declaredMethod = ae.Y0;
                if (declaredMethod == null) {
                    declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    ae.Y0 = declaredMethod;
                }
                declaredMethod.invoke(viewTreeObserver, null);
            } catch (Exception unused) {
            }
        }
        long jD2 = pv4.d(jD, jF);
        qr4 qr4Var2 = this.f.a;
        qr4 qr4VarK1 = qr4Var2 != null ? qr4Var2.k0() : null;
        return pv4.e(pv4.e(jB, jF), qr4VarK1 != null ? qr4VarK1.b0(jF, jD2, i) : 0L);
    }

    public final float e(float f) {
        return this.e ? f * (-1.0f) : f;
    }

    public final long f(long j) {
        return this.e ? pv4.f(j, -1.0f) : j;
    }

    public final Object g(tm4 tm4Var, gg2 gg2Var, dy0 dy0Var) {
        Object objC = this.a.c(tm4Var, new yh2((Object) this, (Object) gg2Var, (cy0) null, (byte) 27), dy0Var);
        return objC == vz0.i ? objC : Unit.a;
    }

    public final float h(long j) {
        return Float.intBitsToFloat((int) (this.d == pz4.m ? j >> 32 : j & 4294967295L));
    }

    public final long i(float f) {
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == pz4.m) {
            return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final float j(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        double dAtan2 = (float) Math.atan2(Math.abs(Float.intBitsToFloat(i)), Math.abs(Float.intBitsToFloat(i2)));
        pz4 pz4Var = this.d;
        if (dAtan2 >= 0.7853981633974483d) {
            if (pz4Var == pz4.i) {
                return Float.intBitsToFloat(i);
            }
            return 0.0f;
        }
        if (pz4Var == pz4.m) {
            return Float.intBitsToFloat(i2);
        }
        return 0.0f;
    }
}
