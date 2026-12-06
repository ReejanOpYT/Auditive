package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class me8 extends ee8 implements RandomAccess, re8 {
    public static final float[] o;
    public static final me8 p;
    public float[] m;
    public int n;

    static {
        float[] fArr = new float[0];
        o = fArr;
        p = new me8(fArr, 0, false);
    }

    public me8(float[] fArr, int i, boolean z) {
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
            ed0.k(km6.F(this.n, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        float[] fArr = this.m;
        int length = fArr.length;
        if (i2 < length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[ph7.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, fArr2, 0, i);
            System.arraycopy(this.m, i, fArr2, i3, this.n - i);
            this.m = fArr2;
        }
        this.m[i] = fFloatValue;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ee8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        Charset charset = ve8.a;
        collection.getClass();
        if (!(collection instanceof me8)) {
            return super.addAll(collection);
        }
        me8 me8Var = (me8) collection;
        int i = me8Var.n;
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
        System.arraycopy(me8Var.m, 0, fArrCopyOf, this.n, me8Var.n);
        this.n = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(int i) {
        if (i < 0 || i >= this.n) {
            ed0.k(km6.F(this.n, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.ee8, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof me8)) {
            return super.equals(obj);
        }
        me8 me8Var = (me8) obj;
        if (this.n == me8Var.n) {
            float[] fArr = me8Var.m;
            for (int i = 0; i < this.n; i++) {
                if (Float.floatToIntBits(this.m[i]) == Float.floatToIntBits(fArr[i])) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        b(i);
        return Float.valueOf(this.m[i]);
    }

    @Override // defpackage.ee8, java.util.AbstractList, java.util.Collection, java.util.List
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

    @Override // defpackage.ue8
    public final ue8 r(int i) {
        if (i >= this.n) {
            return new me8(i == 0 ? o : Arrays.copyOf(this.m, i), this.n, true);
        }
        cr4.m();
        return null;
    }

    @Override // defpackage.ee8, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        b(i);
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
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        b(i);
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
        float fFloatValue = ((Float) obj).floatValue();
        a();
        int i = this.n;
        float[] fArr = this.m;
        int length = fArr.length;
        if (i == length) {
            fArr = new float[ph7.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, fArr, 0, this.n);
            this.m = fArr;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        fArr[i2] = fFloatValue;
        return true;
    }
}
