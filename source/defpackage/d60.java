package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d60 extends i2 implements a93, RandomAccess, hk5 {
    public static final boolean[] o;
    public static final d60 p;
    public boolean[] m;
    public int n;

    static {
        boolean[] zArr = new boolean[0];
        o = zArr;
        p = new d60(zArr, 0, false);
    }

    public d60(boolean[] zArr, int i, boolean z) {
        super(z);
        this.m = zArr;
        this.n = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i < 0 || i > (i2 = this.n)) {
            e18.b(gn4.s(i, "Index:", ", Size:"), this.n);
            return;
        }
        boolean[] zArr = this.m;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[ph7.c(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, zArr2, 0, i);
            System.arraycopy(this.m, i, zArr2, i + 1, this.n - i);
            this.m = zArr2;
        }
        this.m[i] = zBooleanValue;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.i2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = i93.a;
        collection.getClass();
        if (!(collection instanceof d60)) {
            return super.addAll(collection);
        }
        d60 d60Var = (d60) collection;
        int i = d60Var.n;
        if (i == 0) {
            return false;
        }
        int i2 = this.n;
        if (ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArrCopyOf = this.m;
        if (i3 > zArrCopyOf.length) {
            zArrCopyOf = Arrays.copyOf(zArrCopyOf, i3);
            this.m = zArrCopyOf;
        }
        System.arraycopy(d60Var.m, 0, zArrCopyOf, this.n, d60Var.n);
        this.n = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(boolean z) {
        a();
        int i = this.n;
        boolean[] zArr = this.m;
        if (i == zArr.length) {
            zArr = new boolean[ph7.c(zArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, zArr, 0, this.n);
            this.m = zArr;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        zArr[i2] = z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i) {
        if (i < 0 || i >= this.n) {
            e18.b(gn4.s(i, "Index:", ", Size:"), this.n);
        }
    }

    @Override // defpackage.i2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d60)) {
            return super.equals(obj);
        }
        d60 d60Var = (d60) obj;
        if (this.n != d60Var.n) {
            return false;
        }
        boolean[] zArr = d60Var.m;
        for (int i = 0; i < this.n; i++) {
            if (this.m[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.g93
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final d60 c(int i) {
        if (i >= this.n) {
            return new d60(i == 0 ? o : Arrays.copyOf(this.m, i), this.n, true);
        }
        cr4.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        d(i);
        return Boolean.valueOf(this.m[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.n; i2++) {
            int i3 = i * 31;
            boolean z = this.m[i2];
            byte[] bArr = i93.a;
            i = i3 + (z ? 1231 : 1237);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.m[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.i2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        d(i);
        boolean[] zArr = this.m;
        boolean z = zArr[i];
        int i2 = this.n;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.n--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            ed0.k("toIndex < fromIndex");
            return;
        }
        boolean[] zArr = this.m;
        System.arraycopy(zArr, i2, zArr, i, this.n - i2);
        this.n -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        d(i);
        boolean[] zArr = this.m;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Boolean) obj).booleanValue());
        return true;
    }
}
