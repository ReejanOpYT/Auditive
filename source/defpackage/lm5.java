package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lm5 extends j2 implements RandomAccess {
    public static final lm5 o;
    public Object[] m;
    public int n;

    static {
        lm5 lm5Var = new lm5(new Object[0], 0);
        o = lm5Var;
        lm5Var.i = false;
    }

    public lm5(Object[] objArr, int i) {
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
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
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

    @Override // defpackage.h93
    public final h93 c(int i) {
        if (i >= this.n) {
            return new lm5(Arrays.copyOf(this.m, i), this.n);
        }
        cr4.m();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        b(i);
        return this.m[i];
    }

    @Override // defpackage.j2, java.util.AbstractList, java.util.List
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

    @Override // defpackage.j2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i = this.n;
        Object[] objArrCopyOf = this.m;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, ((i * 3) / 2) + 1);
            this.m = objArrCopyOf;
        }
        int i2 = this.n;
        this.n = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
