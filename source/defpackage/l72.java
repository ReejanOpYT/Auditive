package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l72 extends i2 implements d93, RandomAccess, hk5 {
    public static final float[] o;
    public static final l72 p;
    public float[] m;
    public int n;

    static {
        float[] fArr = new float[0];
        o = fArr;
        p = new l72(fArr, 0, false);
    }

    public l72(float[] fArr, int i, boolean z) {
        super(z);
        this.m = fArr;
        this.n = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i < 0 || i > (i2 = this.n)) {
            e18.b(gn4.s(i, "Index:", ", Size:"), this.n);
            return;
        }
        float[] fArr = this.m;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[ph7.c(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, fArr2, 0, i);
            System.arraycopy(this.m, i, fArr2, i + 1, this.n - i);
            this.m = fArr2;
        }
        this.m[i] = fFloatValue;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.i2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        byte[] bArr = i93.a;
        collection.getClass();
        if (!(collection instanceof l72)) {
            return super.addAll(collection);
        }
        l72 l72Var = (l72) collection;
        int i = l72Var.n;
        if (i == 0) {
            return false;
        }
        int i2 = this.n;
        if (ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArrCopyOf = this.m;
        if (i3 > fArrCopyOf.length) {
            fArrCopyOf = Arrays.copyOf(fArrCopyOf, i3);
            this.m = fArrCopyOf;
        }
        System.arraycopy(l72Var.m, 0, fArrCopyOf, this.n, l72Var.n);
        this.n = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(float f) {
        a();
        int i = this.n;
        float[] fArr = this.m;
        if (i == fArr.length) {
            fArr = new float[ph7.c(fArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, fArr, 0, this.n);
            this.m = fArr;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        fArr[i2] = f;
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
        if (!(obj instanceof l72)) {
            return super.equals(obj);
        }
        l72 l72Var = (l72) obj;
        if (this.n != l72Var.n) {
            return false;
        }
        float[] fArr = l72Var.m;
        for (int i = 0; i < this.n; i++) {
            if (Float.floatToIntBits(this.m[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.g93
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final l72 c(int i) {
        if (i >= this.n) {
            return new l72(i == 0 ? o : Arrays.copyOf(this.m, i), this.n, true);
        }
        cr4.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        d(i);
        return Float.valueOf(this.m[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.n; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.m[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.m[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.i2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        a();
        d(i);
        float[] fArr = this.m;
        float f = fArr[i];
        int i2 = this.n;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.n--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            ed0.k("toIndex < fromIndex");
            return;
        }
        float[] fArr = this.m;
        System.arraycopy(fArr, i2, fArr, i, this.n - i2);
        this.n -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        d(i);
        float[] fArr = this.m;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.n;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b(((Float) obj).floatValue());
        return true;
    }
}
