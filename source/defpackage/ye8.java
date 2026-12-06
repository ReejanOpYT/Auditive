package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ye8 extends ee8 implements RandomAccess, te8 {
    public static final long[] o;
    public static final ye8 p;
    public long[] m;
    public int n;

    static {
        long[] jArr = new long[0];
        o = jArr;
        p = new ye8(jArr, 0, false);
    }

    public ye8(long[] jArr, int i, boolean z) {
        super(z);
        this.m = jArr;
        this.n = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i < 0 || i > (i2 = this.n)) {
            ed0.k(km6.F(this.n, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        long[] jArr = this.m;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[ph7.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, jArr2, 0, i);
            System.arraycopy(this.m, i, jArr2, i3, this.n - i);
            this.m = jArr2;
        }
        this.m[i] = jLongValue;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ee8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = ve8.a;
        collection.getClass();
        if (!(collection instanceof ye8)) {
            return super.addAll(collection);
        }
        ye8 ye8Var = (ye8) collection;
        int i = ye8Var.n;
        if (i == 0) {
            return false;
        }
        int i2 = this.n;
        if (ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArrCopyOf = this.m;
        if (i3 > jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3);
            this.m = jArrCopyOf;
        }
        System.arraycopy(ye8Var.m, 0, jArrCopyOf, this.n, ye8Var.n);
        this.n = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final long b(int i) {
        d(i);
        return this.m[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i) {
        if (i < 0 || i >= this.n) {
            ed0.k(km6.F(this.n, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.ee8, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye8)) {
            return super.equals(obj);
        }
        ye8 ye8Var = (ye8) obj;
        if (this.n == ye8Var.n) {
            long[] jArr = ye8Var.m;
            for (int i = 0; i < this.n; i++) {
                if (this.m[i] == jArr[i]) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Long.valueOf(this.m[i]);
    }

    @Override // defpackage.ee8, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.n; i2++) {
            long j = this.m[i2];
            Charset charset = ve8.a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.m[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.ue8
    public final ue8 r(int i) {
        if (i >= this.n) {
            return new ye8(i == 0 ? o : Arrays.copyOf(this.m, i), this.n, true);
        }
        cr4.m();
        return null;
    }

    @Override // defpackage.ee8, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        d(i);
        long[] jArr = this.m;
        long j = jArr[i];
        int i2 = this.n;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.n--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            ed0.k("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.m;
        System.arraycopy(jArr, i2, jArr, i, this.n - i2);
        this.n -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        d(i);
        long[] jArr = this.m;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        int i = this.n;
        long[] jArr = this.m;
        int length = jArr.length;
        if (i == length) {
            jArr = new long[ph7.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, jArr, 0, this.n);
            this.m = jArr;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        jArr[i2] = jLongValue;
        return true;
    }
}
