package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class qm4 implements RandomAccess {
    public Object[] i;
    public zl4 m;
    public int n = 0;

    public qm4(Object[] objArr) {
        this.i = objArr;
    }

    public final void a(int i, Object obj) {
        int i2 = this.n + 1;
        if (this.i.length < i2) {
            n(i2);
        }
        Object[] objArr = this.i;
        int i3 = this.n;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + 1, i3 - i);
        }
        objArr[i] = obj;
        this.n++;
    }

    public final void b(Object obj) {
        int i = this.n + 1;
        if (this.i.length < i) {
            n(i);
        }
        Object[] objArr = this.i;
        int i2 = this.n;
        objArr[i2] = obj;
        this.n = i2 + 1;
    }

    public final void d(int i, qm4 qm4Var) {
        int i2 = qm4Var.n;
        if (i2 == 0) {
            return;
        }
        int i3 = this.n + i2;
        if (this.i.length < i3) {
            n(i3);
        }
        Object[] objArr = this.i;
        int i4 = this.n;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + i2, i4 - i);
        }
        System.arraycopy(qm4Var.i, 0, objArr, i, i2);
        this.n += i2;
    }

    public final void e(int i, List list) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i2 = this.n + size;
        if (this.i.length < i2) {
            n(i2);
        }
        Object[] objArr = this.i;
        int i3 = this.n;
        if (i != i3) {
            System.arraycopy(objArr, i, objArr, i + size, i3 - i);
        }
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            objArr[i + i4] = list.get(i4);
        }
        this.n += size;
    }

    public final boolean f(int i, Collection collection) {
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i3 = this.n + size;
        if (this.i.length < i3) {
            n(i3);
        }
        Object[] objArr = this.i;
        int i4 = this.n;
        if (i != i4) {
            System.arraycopy(objArr, i, objArr, i + size, i4 - i);
        }
        for (Object obj : collection) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                o90.O();
                throw null;
            }
            objArr[i2 + i] = obj;
            i2 = i5;
        }
        this.n += size;
        return true;
    }

    public final List g() {
        zl4 zl4Var = this.m;
        if (zl4Var != null) {
            return zl4Var;
        }
        zl4 zl4Var2 = new zl4(this, (byte) 1);
        this.m = zl4Var2;
        return zl4Var2;
    }

    public final void h() {
        Object[] objArr = this.i;
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.n = 0;
    }

    public final boolean i(Object obj) {
        int i = this.n - 1;
        if (i >= 0) {
            for (int i2 = 0; !ua3.m(this.i[i2], obj); i2++) {
                if (i2 != i) {
                }
            }
            return true;
        }
        return false;
    }

    public final int j(Object obj) {
        Object[] objArr = this.i;
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            if (ua3.m(obj, objArr[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final boolean k(Object obj) {
        int iJ = j(obj);
        if (iJ < 0) {
            return false;
        }
        l(iJ);
        return true;
    }

    public final Object l(int i) {
        Object[] objArr = this.i;
        Object obj = objArr[i];
        int i2 = this.n;
        if (i != i2 - 1) {
            int i3 = i + 1;
            System.arraycopy(objArr, i3, objArr, i, i2 - i3);
        }
        int i4 = this.n - 1;
        this.n = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void m(int i, int i2) {
        if (i2 > i) {
            int i3 = this.n;
            if (i2 < i3) {
                Object[] objArr = this.i;
                System.arraycopy(objArr, i2, objArr, i, i3 - i2);
            }
            int i4 = this.n;
            int i5 = i4 - (i2 - i);
            int i6 = i4 - 1;
            if (i5 <= i6) {
                int i7 = i5;
                while (true) {
                    this.i[i7] = null;
                    if (i7 == i6) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
            this.n = i5;
        }
    }

    public final void n(int i) {
        Object[] objArr = this.i;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.i = objArr2;
    }
}
