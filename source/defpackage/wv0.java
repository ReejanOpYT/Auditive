package defpackage;

import java.util.HashMap;
import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wv0 {
    public final ClassFileWriter a;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public final HashMap j = new HashMap();
    public final HashMap k = new HashMap();
    public int i = 1;
    public byte[] l = new byte[256];
    public int h = 0;

    public wv0(ClassFileWriter classFileWriter) {
        this.a = classFileWriter;
    }

    public static int m(int i, int i2, String str) {
        int i3 = 65535;
        if ((i2 - i) * 3 > 65535) {
            while (i != i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == 0 || cCharAt > 127) {
                    i3 = cCharAt < 2047 ? i3 - 2 : i3 - 3;
                } else {
                    i3--;
                }
                if (i3 < 0) {
                    return i;
                }
                i++;
            }
        }
        return i2;
    }

    public final short a(String str) {
        String str2;
        HashMap map = this.f;
        int iIntValue = ((Integer) map.getOrDefault(str, -1)).intValue();
        if (iIntValue == -1) {
            if (str.indexOf(46) > 0) {
                String slashedForm = ClassFileWriter.getSlashedForm(str);
                Integer num = (Integer) map.getOrDefault(slashedForm, -1);
                int iIntValue2 = num.intValue();
                if (iIntValue2 != -1) {
                    map.put(str, num);
                }
                str2 = slashedForm;
                iIntValue = iIntValue2;
            } else {
                str2 = str;
            }
            if (iIntValue == -1) {
                short sJ = j(str2);
                k(3);
                byte[] bArr = this.l;
                int i = this.h;
                int i2 = i + 1;
                this.h = i2;
                bArr[i] = 7;
                this.h = ClassFileWriter.putInt16(sJ, bArr, i2);
                iIntValue = this.i;
                this.i = iIntValue + 1;
                map.put(str2, Integer.valueOf(iIntValue));
                if (!str.equals(str2)) {
                    map.put(str, Integer.valueOf(iIntValue));
                }
            }
        }
        n(iIntValue, str);
        this.k.put(Integer.valueOf(iIntValue), (byte) 7);
        return (short) iIntValue;
    }

    public final int b(double d) {
        k(9);
        byte[] bArr = this.l;
        int i = this.h;
        this.h = i + 1;
        bArr[i] = 6;
        this.h = ClassFileWriter.putInt64(Double.doubleToLongBits(d), this.l, this.h);
        int i2 = this.i;
        this.i = i2 + 2;
        this.k.put(Integer.valueOf(i2), (byte) 6);
        return i2;
    }

    public final int c(float f) {
        k(5);
        byte[] bArr = this.l;
        int i = this.h;
        this.h = i + 1;
        bArr[i] = 4;
        this.h = ClassFileWriter.putInt32(Float.floatToIntBits(f), this.l, this.h);
        this.k.put(Integer.valueOf(this.i), (byte) 4);
        int i2 = this.i;
        this.i = i2 + 1;
        return i2;
    }

    public final int d(int i) {
        k(5);
        byte[] bArr = this.l;
        int i2 = this.h;
        int i3 = i2 + 1;
        this.h = i3;
        bArr[i2] = 3;
        this.h = ClassFileWriter.putInt32(i, bArr, i3);
        this.k.put(Integer.valueOf(this.i), (byte) 3);
        int i4 = this.i;
        this.i = i4 + 1;
        return (short) i4;
    }

    public final int e(long j) {
        k(9);
        byte[] bArr = this.l;
        int i = this.h;
        int i2 = i + 1;
        this.h = i2;
        bArr[i] = 5;
        this.h = ClassFileWriter.putInt64(j, bArr, i2);
        int i3 = this.i;
        this.i = i3 + 2;
        this.k.put(Integer.valueOf(i3), (byte) 5);
        return i3;
    }

    public final int f(String str) {
        int iJ = j(str) & 65535;
        Integer numValueOf = Integer.valueOf(iJ);
        HashMap map = this.b;
        int iIntValue = ((Integer) map.getOrDefault(numValueOf, -1)).intValue();
        if (iIntValue == -1) {
            iIntValue = this.i;
            this.i = iIntValue + 1;
            k(3);
            byte[] bArr = this.l;
            int i = this.h;
            int i2 = i + 1;
            this.h = i2;
            bArr[i] = 8;
            this.h = ClassFileWriter.putInt16(iJ, bArr, i2);
            map.put(Integer.valueOf(iJ), Integer.valueOf(iIntValue));
        }
        this.k.put(Integer.valueOf(iIntValue), (byte) 8);
        return iIntValue;
    }

    public final short g(jl0 jl0Var) {
        HashMap map = this.g;
        int iIntValue = ((Integer) map.getOrDefault(jl0Var, -1)).intValue();
        if (iIntValue == -1) {
            jl0Var.getClass();
            short sH = h("org.mozilla.javascript.optimizer.Bootstrapper", "bootstrap", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;");
            k(4);
            byte[] bArr = this.l;
            int i = this.h;
            int i2 = i + 1;
            this.h = i2;
            bArr[i] = 15;
            int i3 = i + 2;
            this.h = i3;
            bArr[i2] = 6;
            this.h = ClassFileWriter.putInt16(sH, bArr, i3);
            iIntValue = this.i;
            this.i = iIntValue + 1;
            map.put(jl0Var, Integer.valueOf(iIntValue));
            this.k.put(Integer.valueOf(iIntValue), (byte) 15);
        }
        return (short) iIntValue;
    }

    public final short h(String str, String str2, String str3) {
        w42 w42Var = new w42(str, str2, str3);
        HashMap map = this.e;
        int iIntValue = ((Integer) map.getOrDefault(w42Var, -1)).intValue();
        if (iIntValue == -1) {
            short sI = i(str2, str3);
            short sA = a(str);
            k(5);
            byte[] bArr = this.l;
            int i = this.h;
            int i2 = i + 1;
            this.h = i2;
            bArr[i] = 10;
            int iPutInt16 = ClassFileWriter.putInt16(sA, bArr, i2);
            this.h = iPutInt16;
            this.h = ClassFileWriter.putInt16(sI, this.l, iPutInt16);
            iIntValue = this.i;
            this.i = iIntValue + 1;
            map.put(w42Var, Integer.valueOf(iIntValue));
        }
        n(iIntValue, w42Var);
        this.k.put(Integer.valueOf(iIntValue), (byte) 10);
        return (short) iIntValue;
    }

    public final short i(String str, String str2) {
        short sJ = j(str);
        short sJ2 = j(str2);
        k(5);
        byte[] bArr = this.l;
        int i = this.h;
        int i2 = i + 1;
        this.h = i2;
        bArr[i] = 12;
        int iPutInt16 = ClassFileWriter.putInt16(sJ, bArr, i2);
        this.h = iPutInt16;
        this.h = ClassFileWriter.putInt16(sJ2, this.l, iPutInt16);
        this.k.put(Integer.valueOf(this.i), (byte) 12);
        int i3 = this.i;
        this.i = i3 + 1;
        return (short) i3;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    public final short j(String str) {
        boolean z;
        HashMap map = this.c;
        int iIntValue = ((Integer) map.getOrDefault(str, -1)).intValue();
        if (iIntValue == -1) {
            int length = str.length();
            if (length > 65535) {
                z = true;
            } else {
                k((length * 3) + 3);
                int i = this.h;
                this.l[i] = 1;
                int i2 = i + 3;
                char[] charBuffer = this.a.getCharBuffer(length);
                str.getChars(0, length, charBuffer, 0);
                for (int i3 = 0; i3 != length; i3++) {
                    char c = charBuffer[i3];
                    if (c == 0 || c > 127) {
                        byte[] bArr = this.l;
                        if (c > 2047) {
                            bArr[i2] = (byte) ((c >> '\f') | 224);
                            int i4 = i2 + 2;
                            bArr[i2 + 1] = (byte) (((c >> 6) & 63) | Token.CASE);
                            i2 += 3;
                            bArr[i4] = (byte) ((c & '?') | Token.CASE);
                        } else {
                            int i5 = i2 + 1;
                            bArr[i2] = (byte) ((c >> 6) | 192);
                            i2 += 2;
                            bArr[i5] = (byte) ((c & '?') | Token.CASE);
                        }
                    } else {
                        this.l[i2] = (byte) c;
                        i2++;
                    }
                }
                int i6 = this.h;
                int i7 = i2 - (i6 + 3);
                if (i7 > 65535) {
                    z = true;
                } else {
                    byte[] bArr2 = this.l;
                    bArr2[i6 + 1] = (byte) (i7 >>> 8);
                    bArr2[i6 + 2] = (byte) i7;
                    this.h = i2;
                    iIntValue = this.i;
                    this.i = iIntValue + 1;
                    map.put(str, Integer.valueOf(iIntValue));
                    z = false;
                }
            }
            if (z) {
                ed0.j("Too big string");
                return (short) 0;
            }
        }
        n(iIntValue, str);
        this.k.put(Integer.valueOf(iIntValue), (byte) 1);
        return (short) iIntValue;
    }

    public final void k(int i) {
        int i2 = this.h;
        int i3 = i + i2;
        byte[] bArr = this.l;
        if (i3 > bArr.length) {
            int length = bArr.length * 2;
            if (i3 <= length) {
                i3 = length;
            }
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.l = bArr2;
        }
    }

    public final Object l(int i) {
        return this.j.get(Integer.valueOf(i));
    }

    public final void n(int i, Object obj) {
        this.j.put(Integer.valueOf(i), obj);
    }
}
