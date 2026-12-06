package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cy5 extends i1 implements RandomAccess {
    public final Object[] i;
    public final int m;
    public int n;
    public int o;

    public cy5(Object[] objArr, int i) {
        this.i = objArr;
        if (i < 0) {
            ed0.d(gn4.l(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.m = objArr.length;
            this.o = i;
        } else {
            StringBuilder sbS = gn4.s(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbS.append(objArr.length);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
    }

    @Override // defpackage.c0
    public final int a() {
        return this.o;
    }

    public final void b(int i) {
        if (i < 0) {
            ed0.d(gn4.l(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.o) {
            StringBuilder sbS = gn4.s(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbS.append(this.o);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        if (i > 0) {
            int i2 = this.n;
            int i3 = this.m;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.i;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.n = i4;
            this.o -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.o;
        if (i < 0 || i >= i2) {
            ed0.k(oj5.k("index: ", i, ", size: ", i2));
            return null;
        }
        return this.i[(this.n + i) % this.m];
    }

    @Override // defpackage.i1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new by5(this);
    }

    @Override // defpackage.c0, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.o;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.o;
        int i3 = this.n;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.i;
            if (i5 >= i2 || i3 >= this.m) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.c0, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }
}
