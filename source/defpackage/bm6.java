package defpackage;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class bm6 {
    public int[] i;
    public Object[] m;
    public int n;

    public bm6(int i) {
        this.i = i == 0 ? fu4.g0 : new int[i];
        this.m = i == 0 ? fu4.i0 : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.n * 2;
        Object[] objArr = this.m;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.n;
        if (i2 == 0) {
            return -1;
        }
        int iM = fu4.M(this.i, i2, i);
        if (iM < 0 || ua3.m(obj, this.m[iM << 1])) {
            return iM;
        }
        int i3 = iM + 1;
        while (i3 < i2 && this.i[i3] == i) {
            if (ua3.m(obj, this.m[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iM - 1; i4 >= 0 && this.i[i4] == i; i4--) {
            if (ua3.m(obj, this.m[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        int i = this.n;
        if (i > 0) {
            this.i = fu4.g0;
            this.m = fu4.i0;
            i = 0;
            this.n = 0;
        }
        if (i <= 0) {
            return;
        }
        ed0.i();
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.n;
        if (i == 0) {
            return -1;
        }
        int iM = fu4.M(this.i, i, 0);
        if (iM < 0 || this.m[iM << 1] == null) {
            return iM;
        }
        int i2 = iM + 1;
        while (i2 < i && this.i[i2] == 0) {
            if (this.m[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iM - 1; i3 >= 0 && this.i[i3] == 0; i3--) {
            if (this.m[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object e(int i) {
        boolean z = false;
        if (i >= 0 && i < this.n) {
            z = true;
        }
        if (z) {
            return this.m[i << 1];
        }
        ed0.j(gn4.l(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof bm6) {
                int i = this.n;
                if (i != ((bm6) obj).n) {
                    return false;
                }
                bm6 bm6Var = (bm6) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objE = e(i2);
                    Object objH = h(i2);
                    Object obj2 = bm6Var.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !bm6Var.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.n != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.n;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objE2 = e(i4);
                Object objH2 = h(i4);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.n)) {
            ed0.j(gn4.l(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.m;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.i;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                qr.L(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.m;
                qr.M(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.m;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.i = Arrays.copyOf(iArr, i7);
            this.m = Arrays.copyOf(this.m, i7 << 1);
            if (i2 != this.n) {
                ed0.i();
                return null;
            }
            if (i > 0) {
                qr.L(0, 0, i, iArr, this.i);
                qr.M(0, 0, i3, objArr, this.m);
            }
            if (i < i4) {
                int i8 = i + 1;
                qr.L(i, i8, i2, iArr, this.i);
                qr.M(i3, i8 << 1, i2 << 1, objArr, this.m);
            }
        }
        if (i2 == this.n) {
            this.n = i4;
            return obj;
        }
        ed0.i();
        return null;
    }

    public final Object g(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.n) {
            z = true;
        }
        if (!z) {
            ed0.j(gn4.l(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.m;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.m[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.m[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i) {
        boolean z = false;
        if (i >= 0 && i < this.n) {
            z = true;
        }
        if (z) {
            return this.m[(i << 1) + 1];
        }
        ed0.j(gn4.l(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final int hashCode() {
        int[] iArr = this.i;
        Object[] objArr = this.m;
        int i = this.n;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.n <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.n;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i2 = (iB << 1) + 1;
            Object[] objArr = this.m;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iB;
        int[] iArr = this.i;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.i = Arrays.copyOf(iArr, i4);
            this.m = Arrays.copyOf(this.m, i4 << 1);
            if (i != this.n) {
                ed0.i();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.i;
            int i5 = i3 + 1;
            qr.L(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.m;
            qr.M(i5 << 1, i3 << 1, this.n << 1, objArr2, objArr2);
        }
        int i6 = this.n;
        if (i == i6) {
            int[] iArr3 = this.i;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.m;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.n = i6 + 1;
                return null;
            }
        }
        ed0.i();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !ua3.m(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !ua3.m(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }

    public final int size() {
        return this.n;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.n * 28);
        sb.append('{');
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objE = e(i2);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i2);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }
}
