package defpackage;

import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class vn0 {
    public static final long b = l13.c(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final /* synthetic */ int h = 0;
    public final long a;

    static {
        l13.c(4282664004L);
        l13.c(4287137928L);
        l13.c(4291611852L);
        c = l13.c(4294967295L);
        d = l13.c(4294901760L);
        l13.c(4278255360L);
        e = l13.c(4278190335L);
        l13.c(4294967040L);
        l13.c(4278255615L);
        l13.c(4294902015L);
        f = l13.b(0);
        float[] fArr = mo0.a;
        g = l13.a(0.0f, 0.0f, 0.0f, 0.0f, mo0.u);
    }

    public /* synthetic */ vn0(long j) {
        this.a = j;
    }

    public static final /* synthetic */ vn0 a(long j) {
        return new vn0(j);
    }

    public static final long b(long j, io0 io0Var) {
        mv0 mv0VarD;
        io0 io0VarF = f(j);
        int i = io0VarF.c;
        int i2 = io0Var.c;
        if ((i | i2) < 0) {
            mv0VarD = ua3.D(io0VarF, io0Var);
        } else {
            pl4 pl4Var = nv0.a;
            int i3 = i | (i2 << 6);
            Object objB = pl4Var.b(i3);
            if (objB == null) {
                objB = ua3.D(io0VarF, io0Var);
                pl4Var.i(i3, objB);
            }
            mv0VarD = (mv0) objB;
        }
        return mv0VarD.a(j);
    }

    public static long c(long j, float f2) {
        return l13.a(h(j), g(j), e(j), f2, f(j));
    }

    public static final float d(long j) {
        float fT;
        float f2;
        if ((63 & j) == 0) {
            fT = (float) dk6.t((j >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fT = (float) dk6.t((j >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fT / f2;
    }

    public static final float e(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) dk6.t((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + Token.ASSIGN_MOD;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - j72.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final io0 f(long j) {
        float[] fArr = mo0.a;
        return mo0.y[(int) (j & 63)];
    }

    public static final float g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) dk6.t((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + Token.ASSIGN_MOD;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - j72.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static final float h(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) dk6.t((j >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 48) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + Token.ASSIGN_MOD;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - j72.a;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i3 << 23) | (i4 << 16) | i2);
    }

    public static String i(long j) {
        float fH = h(j);
        float fG = g(j);
        float fE = e(j);
        float fD = d(j);
        String str = f(j).a;
        StringBuilder sbS = g21.s("Color(", fH, ", ", fG, ", ");
        sbS.append(fE);
        sbS.append(", ");
        sbS.append(fD);
        sbS.append(", ");
        return oj5.o(sbS, str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vn0) {
            return this.a == ((vn0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
