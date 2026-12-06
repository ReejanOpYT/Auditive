package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class km5 extends i2 implements RandomAccess {
    public static final Object[] o;
    public static final km5 p;
    public Object[] m;
    public int n;

    static {
        Object[] objArr = new Object[0];
        o = objArr;
        p = new km5(0, false, objArr);
    }

    public km5(int i, boolean z, Object[] objArr) {
        super(z);
        this.m = objArr;
        this.n = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.n)) {
            e18.b(gn4.s(i, "Index:", ", Size:"), this.n);
            return;
        }
        Object[] objArr = this.m;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[ph7.c(objArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, objArr2, 0, i);
            System.arraycopy(this.m, i, objArr2, i + 1, this.n - i);
            this.m = objArr2;
        }
        this.m[i] = obj;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i) {
        if (i < 0 || i >= this.n) {
            e18.b(gn4.s(i, "Index:", ", Size:"), this.n);
        }
    }

    @Override // defpackage.g93
    public final g93 c(int i) {
        if (i >= this.n) {
            return new km5(this.n, true, i == 0 ? o : Arrays.copyOf(this.m, i));
        }
        cr4.m();
        return null;
    }

    @Override // defpackage.i2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (!(obj instanceof RandomAccess)) {
                return super.equals(obj);
            }
            List list = (List) obj;
            int i = this.n;
            if (i == list.size()) {
                if (!(obj instanceof km5)) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (this.m[i2].equals(list.get(i2))) {
                        }
                    }
                    return true;
                }
                km5 km5Var = (km5) obj;
                for (int i3 = 0; i3 < i; i3++) {
                    if (this.m[i3].equals(km5Var.m[i3])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        b(i);
        return this.m[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.n;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.m[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // defpackage.i2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        b(i);
        Object[] objArr = this.m;
        Object obj = objArr[i];
        int i2 = this.n;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.n--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        a();
        b(i);
        Object[] objArr = this.m;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i = this.n;
        Object[] objArrCopyOf = this.m;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(this.m, ph7.c(objArrCopyOf.length, 3, 2, 1, 10));
            this.m = objArrCopyOf;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
