package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u73 extends i2 implements e93, RandomAccess, hk5 {
    public static final int[] o;
    public static final u73 p;
    public int[] m;
    public int n;

    static {
        int[] iArr = new int[0];
        o = iArr;
        p = new u73(iArr, 0, false);
    }

    public u73(int[] iArr, int i, boolean z) {
        super(z);
        this.m = iArr;
        this.n = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i < 0 || i > (i2 = this.n)) {
            e18.b(gn4.s(i, "Index:", ", Size:"), this.n);
            return;
        }
        int[] iArr = this.m;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[ph7.c(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, iArr2, 0, i);
            System.arraycopy(this.m, i, iArr2, i + 1, this.n - i);
            this.m = iArr2;
        }
        this.m[i] = iIntValue;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.i2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = i93.a;
        collection.getClass();
        if (!(collection instanceof u73)) {
            return super.addAll(collection);
        }
        u73 u73Var = (u73) collection;
        int i = u73Var.n;
        if (i == 0) {
            return false;
        }
        int i2 = this.n;
        if (ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArrCopyOf = this.m;
        if (i3 > iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            this.m = iArrCopyOf;
        }
        System.arraycopy(u73Var.m, 0, iArrCopyOf, this.n, u73Var.n);
        this.n = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i) {
        a();
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            iArr = new int[ph7.c(iArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, iArr, 0, this.n);
            this.m = iArr;
        }
        int i3 = this.n;
        this.n = i3 + 1;
        iArr[i3] = i;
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
        if (!(obj instanceof u73)) {
            return super.equals(obj);
        }
        u73 u73Var = (u73) obj;
        if (this.n != u73Var.n) {
            return false;
        }
        int[] iArr = u73Var.m;
        for (int i = 0; i < this.n; i++) {
            if (this.m[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i) {
        d(i);
        return this.m[i];
    }

    @Override // defpackage.g93
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final u73 c(int i) {
        if (i >= this.n) {
            return new u73(i == 0 ? o : Arrays.copyOf(this.m, i), this.n, true);
        }
        cr4.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return Integer.valueOf(f(i));
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.n; i2++) {
            i = (i * 31) + this.m[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.m[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.i2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        d(i);
        int[] iArr = this.m;
        int i2 = iArr[i];
        int i3 = this.n;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.n--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            ed0.k("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.m;
        System.arraycopy(iArr, i2, iArr, i, this.n - i2);
        this.n -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        d(i);
        int[] iArr = this.m;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Integer) obj).intValue());
        return true;
    }
}
