package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ph1 extends i2 implements b93, RandomAccess, hk5 {
    public static final double[] o;
    public static final ph1 p;
    public double[] m;
    public int n;

    static {
        double[] dArr = new double[0];
        o = dArr;
        p = new ph1(dArr, 0, false);
    }

    public ph1(double[] dArr, int i, boolean z) {
        super(z);
        this.m = dArr;
        this.n = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i < 0 || i > (i2 = this.n)) {
            e18.b(gn4.s(i, "Index:", ", Size:"), this.n);
            return;
        }
        double[] dArr = this.m;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[ph7.c(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, dArr2, 0, i);
            System.arraycopy(this.m, i, dArr2, i + 1, this.n - i);
            this.m = dArr2;
        }
        this.m[i] = dDoubleValue;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.i2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = i93.a;
        collection.getClass();
        if (!(collection instanceof ph1)) {
            return super.addAll(collection);
        }
        ph1 ph1Var = (ph1) collection;
        int i = ph1Var.n;
        if (i == 0) {
            return false;
        }
        int i2 = this.n;
        if (ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArrCopyOf = this.m;
        if (i3 > dArrCopyOf.length) {
            dArrCopyOf = Arrays.copyOf(dArrCopyOf, i3);
            this.m = dArrCopyOf;
        }
        System.arraycopy(ph1Var.m, 0, dArrCopyOf, this.n, ph1Var.n);
        this.n = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(double d) {
        a();
        int i = this.n;
        double[] dArr = this.m;
        if (i == dArr.length) {
            dArr = new double[ph7.c(dArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, dArr, 0, this.n);
            this.m = dArr;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        dArr[i2] = d;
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
        if (!(obj instanceof ph1)) {
            return super.equals(obj);
        }
        ph1 ph1Var = (ph1) obj;
        if (this.n != ph1Var.n) {
            return false;
        }
        double[] dArr = ph1Var.m;
        for (int i = 0; i < this.n; i++) {
            if (Double.doubleToLongBits(this.m[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.g93
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ph1 c(int i) {
        if (i >= this.n) {
            return new ph1(i == 0 ? o : Arrays.copyOf(this.m, i), this.n, true);
        }
        cr4.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        d(i);
        return Double.valueOf(this.m[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.n; i++) {
            iA = (iA * 31) + i93.a(Double.doubleToLongBits(this.m[i]));
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.m[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.i2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        d(i);
        double[] dArr = this.m;
        double d = dArr[i];
        int i2 = this.n;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.n--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            ed0.k("toIndex < fromIndex");
            return;
        }
        double[] dArr = this.m;
        System.arraycopy(dArr, i2, dArr, i, this.n - i2);
        this.n -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        d(i);
        double[] dArr = this.m;
        double d = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Double) obj).doubleValue());
        return true;
    }
}
