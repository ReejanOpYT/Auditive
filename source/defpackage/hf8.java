package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hf8 extends ee8 implements RandomAccess {
    public static final Object[] o;
    public static final hf8 p;
    public Object[] m;
    public int n;

    static {
        Object[] objArr = new Object[0];
        o = objArr;
        p = new hf8(0, false, objArr);
    }

    public hf8(int i, boolean z, Object[] objArr) {
        super(z);
        this.m = objArr;
        this.n = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.n)) {
            ed0.k(km6.F(this.n, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        Object[] objArr = this.m;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[ph7.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.m, 0, objArr2, 0, i);
            System.arraycopy(this.m, i, objArr2, i3, this.n - i);
            this.m = objArr2;
        }
        this.m[i] = obj;
        this.n++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i) {
        if (i < 0 || i >= this.n) {
            ed0.k(km6.F(this.n, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        b(i);
        return this.m[i];
    }

    @Override // defpackage.ue8
    public final /* bridge */ /* synthetic */ ue8 r(int i) {
        if (i >= this.n) {
            return new hf8(this.n, true, i == 0 ? o : Arrays.copyOf(this.m, i));
        }
        cr4.m();
        return null;
    }

    @Override // defpackage.ee8, java.util.AbstractList, java.util.List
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
        int length = objArrCopyOf.length;
        if (i == length) {
            objArrCopyOf = Arrays.copyOf(this.m, ph7.c(length, 3, 2, 1, 10));
            this.m = objArrCopyOf;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
