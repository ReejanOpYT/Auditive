package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bj0 {
    public static final long[] a;
    public static final byte[] b;

    static {
        long j;
        long j2;
        long j3;
        l13.m(rx2.g, new o70((byte) 12), new k8((byte) 10));
        f83 f83Var = new f83(0, 255, 1);
        ArrayList arrayList = new ArrayList(pn0.S(f83Var, 10));
        Iterator it = f83Var.iterator();
        while (((e83) it).n) {
            int iNextInt = ((x73) it).nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        long[] jArr = new long[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            jArr[i] = ((Number) it2.next()).longValue();
            i++;
        }
        a = jArr;
        f83 f83Var2 = new f83(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(pn0.S(f83Var2, 10));
        Iterator it3 = f83Var2.iterator();
        while (((e83) it3).n) {
            int iNextInt2 = ((x73) it3).nextInt();
            arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
        }
        b = on0.O0(arrayList2);
    }

    public static final boolean a(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 - i != charSequence2.length()) {
            return false;
        }
        for (int i3 = i; i3 < i2; i3++) {
            int iCharAt = charSequence.charAt(i3);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = charSequence2.charAt(i3 - i);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    public static final int b(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        int i3 = 0;
        while (i < i2) {
            int iCharAt = charSequence.charAt(i);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i3 = (i3 * 31) + iCharAt;
            i++;
        }
        return i3;
    }

    public static final void c(pi0 pi0Var, int i) {
        throw new NumberFormatException("Invalid number: " + ((Object) pi0Var) + ", wrong digit: " + pi0Var.charAt(i) + " at position " + i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ac0 ac0Var, int i, dy0 dy0Var) {
        aj0 aj0Var;
        int i2;
        int i3;
        byte[] bArr;
        if (dy0Var instanceof aj0) {
            aj0Var = (aj0) dy0Var;
            int i4 = aj0Var.r;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                aj0Var.r = i4 - Integer.MIN_VALUE;
            } else {
                aj0Var = new aj0(dy0Var);
            }
        } else {
            aj0Var = new aj0(dy0Var);
        }
        Object obj = aj0Var.q;
        int i5 = aj0Var.r;
        vz0 vz0Var = vz0.i;
        if (i5 != 0) {
            if (i5 != 1 && i5 != 2) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = aj0Var.p;
            int i7 = aj0Var.o;
            int i8 = aj0Var.n;
            byte[] bArr2 = aj0Var.m;
            ac0 ac0Var2 = aj0Var.i;
            mt.R(obj);
            i2 = i7;
            i = i8;
            bArr = bArr2;
            i3 = i6;
            ac0Var = ac0Var2;
            break;
        }
        mt.R(obj);
        if (i <= 0) {
            ed0.j("Does only work for positive numbers");
            return null;
        }
        int i9 = 0;
        i2 = i;
        while (true) {
            i3 = i9 + 1;
            bArr = b;
            if (i9 < 8) {
                int i10 = i2 >>> 28;
                i2 <<= 4;
                if (i10 != 0) {
                    byte b2 = bArr[i10];
                    aj0Var.i = ac0Var;
                    aj0Var.m = bArr;
                    aj0Var.n = i;
                    aj0Var.o = i2;
                    aj0Var.p = i3;
                    aj0Var.r = 1;
                    if (oe.P(ac0Var, b2, aj0Var) != vz0Var) {
                        break;
                    }
                } else {
                    i9 = i3;
                }
            }
            return vz0Var;
        }
        while (true) {
            int i11 = i3 + 1;
            if (i3 >= 8) {
                return Unit.a;
            }
            int i12 = i2 >>> 28;
            i2 <<= 4;
            byte b3 = bArr[i12];
            aj0Var.i = ac0Var;
            aj0Var.m = bArr;
            aj0Var.n = i;
            aj0Var.o = i2;
            aj0Var.p = i11;
            aj0Var.r = 2;
            if (oe.P(ac0Var, b3, aj0Var) == vz0Var) {
                return vz0Var;
            }
            i3 = i11;
        }
    }
}
