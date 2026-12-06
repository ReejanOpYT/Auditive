package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pf {
    public final jc1 a;
    public long b = 9205357640488583168L;
    public final rr1 c;
    public final r35 d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final sb1 i;

    public pf(Context context, jc1 jc1Var, long j, f15 f15Var) {
        this.a = jc1Var;
        rr1 rr1Var = new rr1(context, l13.H(j));
        this.c = rr1Var;
        this.d = new r35(Unit.a, y06.B);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        of ofVar = new of(this, (byte) 0);
        gh5 gh5Var = wy6.a;
        az6 az6Var = new az6(null, null, null, ofVar);
        this.i = Build.VERSION.SDK_INT >= 31 ? new dn2(az6Var, this, rr1Var) : new dn2(az6Var, this, rr1Var, f15Var);
    }

    public final void a() {
        boolean z;
        rr1 rr1Var = this.c;
        EdgeEffect edgeEffect = rr1Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = rr1Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = rr1Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = rr1Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0129, code lost:
    
        if (r4 == r6) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r19, defpackage.gg2 r21, defpackage.dy0 r22) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf.b(long, gg2, dy0):java.lang.Object");
    }

    public final long c() {
        long j = this.b;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            j = ic6.j(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void d() {
        if (this.e) {
            this.d.setValue(Unit.a);
        }
    }

    public final boolean e() {
        rr1 rr1Var = this.c;
        EdgeEffect edgeEffect = rr1Var.d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? se.p(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = rr1Var.e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? se.p(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = rr1Var.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? se.p(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = rr1Var.g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? se.p(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final float f(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectB = this.c.b();
        float fS = -fIntBitsToFloat2;
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fS = se.s(edgeEffectB, fS, f);
        } else {
            edgeEffectB.onPull(fS, f);
        }
        return (i2 >= 31 ? se.p(edgeEffectB) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (4294967295L & this.g)) * (-fS) : Float.intBitsToFloat(i);
    }

    public final float g(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectC = this.c.c();
        float f = 1.0f - fIntBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = se.s(edgeEffectC, fIntBitsToFloat2, f);
        } else {
            edgeEffectC.onPull(fIntBitsToFloat2, f);
        }
        return (i2 >= 31 ? se.p(edgeEffectC) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final float h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectD = this.c.d();
        float fS = -fIntBitsToFloat2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fS = se.s(edgeEffectD, fS, fIntBitsToFloat);
        } else {
            edgeEffectD.onPull(fS, fIntBitsToFloat);
        }
        return (i2 >= 31 ? se.p(edgeEffectD) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * (-fS) : Float.intBitsToFloat(i);
    }

    public final float i(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectE = this.c.e();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            fIntBitsToFloat2 = se.s(edgeEffectE, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectE.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i2 >= 31 ? se.p(edgeEffectE) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final void j(long j) {
        boolean zA = en6.a(this.g, 0L);
        boolean zA2 = en6.a(j, this.g);
        this.g = j;
        if (!zA2) {
            int iD = u14.D(Float.intBitsToFloat((int) (j >> 32)));
            long jD = (((long) u14.D(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iD) << 32);
            rr1 rr1Var = this.c;
            rr1Var.c = jD;
            EdgeEffect edgeEffect = rr1Var.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect2 = rr1Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect3 = rr1Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jD & 4294967295L), (int) (jD >> 32));
            }
            EdgeEffect edgeEffect4 = rr1Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jD & 4294967295L), (int) (jD >> 32));
            }
            EdgeEffect edgeEffect5 = rr1Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect6 = rr1Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jD >> 32), (int) (jD & 4294967295L));
            }
            EdgeEffect edgeEffect7 = rr1Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jD & 4294967295L), (int) (jD >> 32));
            }
            EdgeEffect edgeEffect8 = rr1Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jD), (int) (jD >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        a();
    }
}
