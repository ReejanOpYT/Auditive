package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wt5 implements Map, Serializable {
    public static final wt5 r = new wt5(0, null, new Object[0]);
    public transient tt5 i;
    public transient ut5 m;
    public transient vt5 n;
    public final transient Object o;
    public final transient Object[] p;
    public final transient int q;

    public wt5(int i, Object obj, Object[] objArr) {
        this.o = obj;
        this.p = objArr;
        this.q = i;
    }

    public static wt5 a(Map map) {
        if ((map instanceof wt5) && !(map instanceof SortedMap)) {
            return (wt5) map;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        boolean z = setEntrySet instanceof Collection;
        ie2 ie2Var = new ie2(z ? setEntrySet.size() : 4);
        if (z) {
            int size = setEntrySet.size() * 2;
            Object[] objArr = (Object[]) ie2Var.n;
            if (size > objArr.length) {
                ie2Var.n = Arrays.copyOf(objArr, f23.e(objArr.length, size));
            }
        }
        for (Map.Entry entry : setEntrySet) {
            ie2Var.P(entry.getKey(), entry.getValue());
        }
        return ie2Var.g();
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final p23 entrySet() {
        tt5 tt5Var = this.i;
        if (tt5Var != null) {
            return tt5Var;
        }
        tt5 tt5Var2 = new tt5(this, this.p, this.q);
        this.i = tt5Var2;
        return tt5Var2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final g23 values() {
        vt5 vt5Var = this.n;
        if (vt5Var != null) {
            return vt5Var;
        }
        vt5 vt5Var2 = new vt5(this.p, 1, this.q);
        this.n = vt5Var2;
        return vt5Var2;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return ec1.W(obj, this);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            Object[] objArr = this.p;
            if (this.q == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.o;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iG0 = pd1.g0(obj.hashCode());
                    while (true) {
                        int i = iG0 & length;
                        int i2 = bArr[i] & 255;
                        if (i2 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i2])) {
                            obj2 = objArr[i2 ^ 1];
                        } else {
                            iG0 = i + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iG1 = pd1.g0(obj.hashCode());
                    while (true) {
                        int i3 = iG1 & length2;
                        int i4 = sArr[i3] & 65535;
                        if (i4 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i4])) {
                            obj2 = objArr[i4 ^ 1];
                        } else {
                            iG1 = i3 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iG2 = pd1.g0(obj.hashCode());
                    while (true) {
                        int i5 = iG2 & length3;
                        int i6 = iArr[i5];
                        if (i6 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i6])) {
                            obj2 = objArr[i6 ^ 1];
                        } else {
                            iG2 = i5 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return vf1.C(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        ut5 ut5Var = this.m;
        if (ut5Var != null) {
            return ut5Var;
        }
        ut5 ut5Var2 = new ut5(this, new vt5(this.p, 0, this.q));
        this.m = ut5Var2;
        return ut5Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.q;
    }

    public final String toString() {
        int i = this.q;
        b70.g(i, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
        sb.append('{');
        mj7 mj7VarO = ((tt5) entrySet()).iterator();
        boolean z = true;
        while (true) {
            j23 j23Var = (j23) mj7VarO;
            if (!j23Var.hasNext()) {
                sb.append('}');
                return sb.toString();
            }
            Map.Entry entry = (Map.Entry) j23Var.next();
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
    }
}
