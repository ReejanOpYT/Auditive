package defpackage;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class qr extends dr7 {
    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0015 A[RETURN] */
    public static boolean H(int i, int[] iArr) {
        iArr.getClass();
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (i == iArr[i2]) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public static boolean I(Object obj, Object[] objArr) {
        objArr.getClass();
        return a0(obj, objArr) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[RETURN] */
    public static boolean J(char[] cArr, char c) {
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            if (c == cArr[i]) {
                if (i >= 0) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return true;
        }
        return false;
    }

    public static void K(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void L(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr.getClass();
        iArr2.getClass();
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void M(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static void N(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        jArr.getClass();
        jArr2.getClass();
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
    }

    public static /* synthetic */ void O(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        L(i, 0, i2, iArr, iArr2);
    }

    public static /* synthetic */ void P(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        M(0, i, i2, objArr, objArr2);
    }

    public static /* synthetic */ void Q(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        K(i, i2, i3, bArr, bArr2);
    }

    public static byte[] R(int i, byte[] bArr, int i2) {
        bArr.getClass();
        dr7.j(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        bArrCopyOfRange.getClass();
        return bArrCopyOfRange;
    }

    public static Object[] S(Object[] objArr, int i, int i2) {
        objArr.getClass();
        dr7.j(i2, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i, i2);
        objArrCopyOfRange.getClass();
        return objArrCopyOfRange;
    }

    public static void T(int i, int i2, Object obj, Object[] objArr) {
        objArr.getClass();
        Arrays.fill(objArr, i, i2, obj);
    }

    public static void V(long[] jArr, long j) {
        int length = jArr.length;
        jArr.getClass();
        Arrays.fill(jArr, 0, length, j);
    }

    public static List W(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static f83 X(int[] iArr) {
        return new f83(0, iArr.length - 1, 1);
    }

    public static int Y(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }

    public static Long Z(long[] jArr, int i) {
        if (i < 0 || i >= jArr.length) {
            return null;
        }
        return Long.valueOf(jArr[i]);
    }

    public static int a0(Object obj, Object[] objArr) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static String b0(int i, Object[] objArr) {
        int i2 = i & 2;
        String str = VideoStream.RESOLUTION_UNKNOWN;
        String str2 = i2 != 0 ? VideoStream.RESOLUTION_UNKNOWN : "innermostOf(";
        if ((i & 4) == 0) {
            str = ")";
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i3 = 0;
        for (Object obj : objArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) ", ");
            }
            pk6.c(sb, obj, null);
        }
        sb.append((CharSequence) str);
        return sb.toString();
    }

    public static String c0(byte[] bArr, String str, sf2 sf2Var, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        int i2 = i & 2;
        String str2 = VideoStream.RESOLUTION_UNKNOWN;
        String str3 = i2 != 0 ? VideoStream.RESOLUTION_UNKNOWN : "[";
        if ((i & 4) == 0) {
            str2 = "]";
        }
        if ((i & 32) != 0) {
            sf2Var = null;
        }
        bArr.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str3);
        int i3 = 0;
        for (byte b : bArr) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) str);
            }
            if (sf2Var != null) {
                sb.append((CharSequence) sf2Var.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str2);
        return sb.toString();
    }

    public static Float d0(float[] fArr) {
        fArr.getClass();
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    public static byte[] e0(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    public static char f0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            hs6.h("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        ed0.j("Array has more than one element.");
        return (char) 0;
    }

    public static List g0(int i, byte[] bArr) {
        if (i < 0) {
            ed0.d(gn4.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return pt1.i;
        }
        if (i >= bArr.length) {
            return j0(bArr);
        }
        if (i == 1) {
            return o90.D(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static List h0(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0) {
            ed0.d(gn4.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return pt1.i;
        }
        if (i >= objArr.length) {
            return l0(objArr);
        }
        if (i == 1) {
            return o90.D(objArr[0]);
        }
        List listAsList = Arrays.asList(S(objArr, 0, i));
        listAsList.getClass();
        return listAsList;
    }

    public static final void i0(Object[] objArr, AbstractSet abstractSet) {
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List j0(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return pt1.i;
        }
        if (length == 1) {
            return o90.D(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b : bArr) {
            arrayList.add(Byte.valueOf(b));
        }
        return arrayList;
    }

    public static List k0(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return pt1.i;
        }
        if (length == 1) {
            return o90.D(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List l0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return pt1.i;
        }
        if (length == 1) {
            return o90.D(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }

    public static Set m0(Object[] objArr) {
        int length = objArr.length;
        if (length == 0) {
            return wt1.i;
        }
        if (length == 1) {
            return ic6.w(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(r04.J(objArr.length));
        i0(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
