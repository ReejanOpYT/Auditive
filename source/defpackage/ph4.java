package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ph4 {
    public static final yb0 a;
    public static final yb0 b;

    static {
        byte[] bArrI = jl6.i("\r\n");
        a = new yb0(0, bArrI, bArrI.length);
        b = new yb0(new byte[]{45, 45});
    }

    public static final void a(ys5 ys5Var, byte[] bArr, byte b2) {
        int i = ys5Var.i;
        if (i >= bArr.length) {
            gc2.k("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        } else {
            ys5Var.i = i + 1;
            bArr[i] = b2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x018e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01ac, code lost:
    
        if (r5.f(r6) == r11) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.yb0 r29, defpackage.d01 r30, defpackage.oa0 r31, defpackage.mx2 r32, long r33, defpackage.dy0 r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph4.b(yb0, d01, oa0, mx2, long, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(d01 d01Var, dy0 dy0Var) throws Throwable {
        nh4 nh4Var;
        Throwable th;
        qi0 qi0Var;
        if (dy0Var instanceof nh4) {
            nh4Var = (nh4) dy0Var;
            int i = nh4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                nh4Var.n = i - Integer.MIN_VALUE;
            } else {
                nh4Var = new nh4(dy0Var);
            }
        } else {
            nh4Var = new nh4(dy0Var);
        }
        Object obj = nh4Var.m;
        int i2 = nh4Var.n;
        if (i2 == 0) {
            mt.R(obj);
            qi0 qi0Var2 = new qi0();
            try {
                nh4Var.i = qi0Var2;
                nh4Var.n = 1;
                Object objC = vx2.c(d01Var, qi0Var2, new n02(), nh4Var);
                vz0 vz0Var = vz0.i;
                if (objC == vz0Var) {
                    return vz0Var;
                }
                obj = objC;
                qi0Var = qi0Var2;
            } catch (Throwable th2) {
                th = th2;
                qi0Var = qi0Var2;
                qi0Var.e();
                throw th;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qi0Var = nh4Var.i;
            try {
                mt.R(obj);
            } catch (Throwable th3) {
                th = th3;
                qi0Var.e();
                throw th;
            }
        }
        mx2 mx2Var = (mx2) obj;
        if (mx2Var != null) {
            return mx2Var;
        }
        throw new EOFException("Failed to parse multipart headers: unexpected end of stream");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(xa0 xa0Var, yb0 yb0Var, dy0 dy0Var) {
        oh4 oh4Var;
        if (dy0Var instanceof oh4) {
            oh4Var = (oh4) dy0Var;
            int i = oh4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                oh4Var.n = i - Integer.MIN_VALUE;
            } else {
                oh4Var = new oh4(dy0Var);
            }
        } else {
            oh4Var = new oh4(dy0Var);
        }
        Object objX = oh4Var.m;
        int i2 = oh4Var.n;
        if (i2 == 0) {
            mt.R(objX);
            oh4Var.i = yb0Var;
            oh4Var.n = 1;
            objX = j90.X(xa0Var, yb0Var, oh4Var);
            vz0 vz0Var = vz0.i;
            if (objX == vz0Var) {
                return vz0Var;
            }
        } else {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yb0Var = oh4Var.i;
            mt.R(objX);
        }
        return new Long(((Boolean) objX).booleanValue() ? yb0Var.i.length : 0L);
    }
}
