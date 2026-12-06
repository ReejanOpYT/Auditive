package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class a04 implements Map, Serializable, we3 {
    public static final a04 y;
    public Object[] i;
    public Object[] m;
    public int[] n;
    public int[] o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public b04 u;
    public hg0 v;
    public b04 w;
    public boolean x;

    static {
        a04 a04Var = new a04(0);
        a04Var.x = true;
        y = a04Var;
    }

    public a04(int i) {
        if (i < 0) {
            ed0.j("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.i = objArr;
        this.m = null;
        this.n = iArr;
        this.o = new int[iHighestOneBit];
        this.p = 2;
        this.q = 0;
        this.r = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.p * 2;
            int length = this.o.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.o;
                int i4 = iArr[i];
                if (i4 == 0) {
                    int i5 = this.q;
                    Object[] objArr = this.i;
                    if (i5 >= objArr.length) {
                        f(1);
                        break;
                    }
                    int i6 = i5 + 1;
                    this.q = i6;
                    objArr[i5] = obj;
                    this.n[i5] = i;
                    iArr[i] = i6;
                    this.t++;
                    this.s++;
                    if (i3 > this.p) {
                        this.p = i3;
                    }
                    return i5;
                }
                if (ua3.m(this.i[i4 - 1], obj)) {
                    return -i4;
                }
                i3++;
                if (i3 > i2) {
                    j(this.o.length * 2);
                    break;
                }
                i = i == 0 ? this.o.length - 1 : i - 1;
            }
        }
    }

    public final a04 b() {
        c();
        this.x = true;
        if (this.t > 0) {
            return this;
        }
        a04 a04Var = y;
        a04Var.getClass();
        return a04Var;
    }

    public final void c() {
        if (this.x) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.q - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.n;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.o[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        pd1.b0(this.i, 0, this.q);
        Object[] objArr = this.m;
        if (objArr != null) {
            pd1.b0(objArr, 0, this.q);
        }
        this.t = 0;
        this.q = 0;
        this.s++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.m;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.q;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.n;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.i;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.o[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        pd1.b0(this.i, i3, i);
        if (objArr != null) {
            pd1.b0(objArr, i3, this.q);
        }
        this.q = i3;
    }

    public final boolean e(Collection collection) {
        boolean zM;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iG = g(entry.getKey());
                    if (iG < 0) {
                        zM = false;
                    } else {
                        Object[] objArr = this.m;
                        objArr.getClass();
                        zM = ua3.m(objArr[iG], entry.getValue());
                    }
                    if (!zM) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        b04 b04Var = this.w;
        if (b04Var != null) {
            return b04Var;
        }
        b04 b04Var2 = new b04(this, (byte) 0);
        this.w = b04Var2;
        return b04Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.t == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.i;
        int length = objArr.length;
        int i2 = this.q;
        int i3 = length - i2;
        int i4 = i2 - this.t;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE : 2147483639;
            }
            this.i = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.m;
            this.m = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.n = Arrays.copyOf(this.n, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.o.length) {
                j(iHighestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.p;
        while (true) {
            int i3 = this.o[i];
            if (i3 == 0) {
                return -1;
            }
            int i4 = i3 - 1;
            if (ua3.m(this.i[i4], obj)) {
                return i4;
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.o.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.m;
        objArr.getClass();
        return objArr[iG];
    }

    public final int h(Object obj) {
        int i = this.q;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.n[i] >= 0) {
                Object[] objArr = this.m;
                objArr.getClass();
                if (ua3.m(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        xz3 xz3Var = new xz3(this, (byte) 0);
        int i = 0;
        while (xz3Var.hasNext()) {
            int i2 = xz3Var.i;
            a04 a04Var = (a04) xz3Var.o;
            if (i2 >= a04Var.q) {
                hs6.l();
                return 0;
            }
            xz3Var.i = i2 + 1;
            xz3Var.m = i2;
            Object obj = a04Var.i[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = a04Var.m;
            objArr.getClass();
            Object obj2 = objArr[xz3Var.m];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            xz3Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.r;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.t == 0;
    }

    public final void j(int i) {
        int[] iArr;
        this.s++;
        int i2 = 0;
        if (this.q > this.t) {
            d(false);
        }
        this.o = new int[i];
        this.r = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.q) {
            int i3 = i2 + 1;
            int i4 = i(this.i[i2]);
            int i5 = this.p;
            while (true) {
                iArr = this.o;
                if (iArr[i4] == 0) {
                    break;
                }
                i5--;
                if (i5 < 0) {
                    ed0.l("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                i4 = i4 == 0 ? iArr.length - 1 : i4 - 1;
            }
            iArr[i4] = i3;
            this.n[i2] = i4;
            i2 = i3;
        }
    }

    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int[] iArr;
        Object[] objArr = this.i;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.m;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.n[i];
        loop0: while (true) {
            int i5 = length;
            int i6 = 0;
            do {
                length = length == 0 ? this.o.length - 1 : length - 1;
                int[] iArr2 = this.o;
                i2 = iArr2[length];
                i6++;
                if (i6 > this.p) {
                    iArr2[i5] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i5] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    i4 = i(this.i[i3]) - length;
                    iArr = this.o;
                }
            } while ((i4 & (iArr.length - 1)) < i6);
            iArr[i5] = i2;
            this.n[i3] = i5;
        }
        this.n[i] = -1;
        this.t--;
        this.s++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        b04 b04Var = this.u;
        if (b04Var != null) {
            return b04Var;
        }
        b04 b04Var2 = new b04(this, (byte) 1);
        this.u = b04Var2;
        return b04Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.m;
        if (objArr == null) {
            int length = this.i.length;
            if (length < 0) {
                ed0.j("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.m = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        f(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.m;
            if (objArr == null) {
                int length = this.i.length;
                if (length < 0) {
                    ed0.j("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.m = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!ua3.m(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iG = g(obj);
        if (iG < 0) {
            return null;
        }
        Object[] objArr = this.m;
        objArr.getClass();
        Object obj2 = objArr[iG];
        k(iG);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.t;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.t * 3) + 2);
        sb.append("{");
        int i = 0;
        xz3 xz3Var = new xz3(this, (byte) 0);
        while (xz3Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = xz3Var.i;
            a04 a04Var = (a04) xz3Var.o;
            if (i2 >= a04Var.q) {
                hs6.l();
                return null;
            }
            xz3Var.i = i2 + 1;
            xz3Var.m = i2;
            Object obj = a04Var.i[i2];
            if (obj == a04Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = a04Var.m;
            objArr.getClass();
            Object obj2 = objArr[xz3Var.m];
            if (obj2 == a04Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            xz3Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        hg0 hg0Var = this.v;
        if (hg0Var != null) {
            return hg0Var;
        }
        hg0 hg0Var2 = new hg0(this, (byte) 1);
        this.v = hg0Var2;
        return hg0Var2;
    }

    public a04() {
        this(8);
    }
}
