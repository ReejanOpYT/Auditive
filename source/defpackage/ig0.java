package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ig0 implements Map, we3 {
    public static final String[] t = new String[0];
    public static final Object[] u = new Object[0];
    public static final int[] v = new int[0];
    public String[] i;
    public Object[] m;
    public int n;
    public int[] o;
    public int p;
    public fg0 q;
    public fg0 r;
    public hg0 s;

    public final int a(String str) {
        if (this.n == 0) {
            return -1;
        }
        int iD = f18.d(str);
        int length = this.i.length;
        while (true) {
            int i = iD & (length - 1);
            String str2 = this.i[i];
            if (str2 == null) {
                return -1;
            }
            if (str2.equalsIgnoreCase(str)) {
                return i;
            }
            iD = i + 1;
            length = this.i.length;
        }
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(String str, Object obj) {
        int i;
        int[] iArr;
        String str2;
        str.getClass();
        obj.getClass();
        int i2 = 0;
        if (this.i == t) {
            this.i = new String[8];
            this.m = new Object[8];
            int[] iArr2 = new int[8];
            for (int i3 = 0; i3 < 8; i3++) {
                iArr2[i3] = -1;
            }
            this.o = iArr2;
        }
        int iD = f18.d(str);
        int length = (this.i.length - 1) & iD;
        while (true) {
            String str3 = this.i[length];
            if (str3 == null) {
                int i4 = this.n * 4;
                String[] strArr = this.i;
                if (i4 >= strArr.length * 3) {
                    int length2 = strArr.length * 2;
                    Object[] objArr = this.m;
                    int[] iArr3 = this.o;
                    int i5 = this.p;
                    this.i = new String[length2];
                    this.m = new Object[length2];
                    int[] iArr4 = new int[length2];
                    for (int i6 = 0; i6 < length2; i6++) {
                        iArr4[i6] = -1;
                    }
                    this.o = iArr4;
                    this.n = 0;
                    this.p = 0;
                    for (int i7 = 0; i7 < i5; i7++) {
                        int i8 = iArr3[i7];
                        if (i8 >= 0 && (str2 = strArr[i8]) != null) {
                            Object obj2 = objArr[i8];
                            obj2.getClass();
                            put(str2, obj2);
                        }
                    }
                }
                int length3 = this.i.length;
                while (true) {
                    i = iD & (length3 - 1);
                    String[] strArr2 = this.i;
                    if (strArr2[i] == null) {
                        break;
                    }
                    iD = i + 1;
                    length3 = strArr2.length;
                }
                int i9 = this.p;
                if (i9 == this.o.length && i9 != 0) {
                    int i10 = 0;
                    while (true) {
                        iArr = this.o;
                        if (i2 >= i9) {
                            break;
                        }
                        int i11 = iArr[i2];
                        if (i11 >= 0 && this.i[i11] != null) {
                            iArr[i10] = i11;
                            i10++;
                        }
                        i2++;
                    }
                    int length4 = iArr.length;
                    for (int i12 = i10; i12 < length4; i12++) {
                        this.o[i12] = -1;
                    }
                    this.p = i10;
                    i9 = i10;
                }
                this.i[i] = str;
                this.m[i] = obj;
                int[] iArr5 = this.o;
                this.p = i9 + 1;
                iArr5[i9] = i;
                this.n++;
                return null;
            }
            if (str3.equalsIgnoreCase(str)) {
                Object[] objArr2 = this.m;
                Object obj3 = objArr2[length];
                objArr2[length] = obj;
                return obj3;
            }
            length = (length + 1) & (this.i.length - 1);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (this.n > 0) {
            String[] strArr = this.i;
            qr.T(0, strArr.length, null, strArr);
            Object[] objArr = this.m;
            qr.T(0, objArr.length, null, objArr);
            int[] iArr = this.o;
            int length = iArr.length;
            iArr.getClass();
            Arrays.fill(iArr, 0, length, -1);
            this.n = 0;
            this.p = 0;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return (obj instanceof String) && a((String) obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj == null || this.n == 0) {
            return false;
        }
        int length = this.m.length;
        for (int i = 0; i < length; i++) {
            if (this.i[i] != null && ua3.m(this.m[i], obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        fg0 fg0Var = this.r;
        if (fg0Var != null) {
            return fg0Var;
        }
        fg0 fg0Var2 = new fg0(this, (byte) 0);
        this.r = fg0Var2;
        return fg0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ig0)) {
            return false;
        }
        ig0 ig0Var = (ig0) obj;
        if (ig0Var.n != this.n) {
            return false;
        }
        int length = this.i.length;
        for (int i = 0; i < length; i++) {
            String str = this.i[i];
            if (str != null) {
                if (!ua3.m(ig0Var.get(str), this.m[i])) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iA;
        if ((obj instanceof String) && (iA = a((String) obj)) >= 0) {
            return this.m[iA];
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int length = this.i.length;
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            String str = this.i[i];
            if (str != null) {
                int iD = f18.d(str);
                Object obj = this.m[i];
                iHashCode += iD ^ (obj != null ? obj.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.n == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        fg0 fg0Var = this.q;
        if (fg0Var != null) {
            return fg0Var;
        }
        fg0 fg0Var2 = new fg0(this, (byte) 1);
        this.q = fg0Var2;
        return fg0Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            put((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iA;
        int i;
        if (!(obj instanceof String) || (iA = a((String) obj)) < 0) {
            return null;
        }
        Object obj2 = this.m[iA];
        int i2 = this.p;
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = this.o;
            if (iArr[i3] == iA) {
                iArr[i3] = -1;
                break;
            }
        }
        String[] strArr = this.i;
        strArr[iA] = null;
        this.m[iA] = null;
        this.n--;
        int i4 = iA + 1;
        int length = strArr.length;
        while (true) {
            int i5 = i4 & (length - 1);
            String[] strArr2 = this.i;
            String str = strArr2[i5];
            if (str == null) {
                return obj2;
            }
            Object[] objArr = this.m;
            Object obj3 = objArr[i5];
            strArr2[i5] = null;
            objArr[i5] = null;
            this.n--;
            obj3.getClass();
            int iD = f18.d(str);
            int length2 = this.i.length;
            while (true) {
                i = iD & (length2 - 1);
                String[] strArr3 = this.i;
                String str2 = strArr3[i];
                if (str2 == null) {
                    strArr3[i] = str;
                    this.m[i] = obj3;
                    this.n++;
                    break;
                }
                if (str2.equalsIgnoreCase(str)) {
                    this.m[i] = obj3;
                    break;
                }
                iD = i + 1;
                length2 = this.i.length;
            }
            int i6 = this.p;
            for (int i7 = 0; i7 < i6; i7++) {
                int[] iArr2 = this.o;
                if (iArr2[i7] == i5) {
                    iArr2[i7] = i;
                    break;
                }
            }
            i4 = i5 + 1;
            length = this.i.length;
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.n;
    }

    @Override // java.util.Map
    public final Collection values() {
        hg0 hg0Var = this.s;
        if (hg0Var != null) {
            return hg0Var;
        }
        hg0 hg0Var2 = new hg0(this);
        this.s = hg0Var2;
        return hg0Var2;
    }
}
