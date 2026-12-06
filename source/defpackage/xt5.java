package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xt5 extends p23 {
    public static final Object[] t;
    public static final xt5 u;
    public final transient Object[] o;
    public final transient int p;
    public final transient Object[] q;
    public final transient int r;
    public final transient int s;

    static {
        Object[] objArr = new Object[0];
        t = objArr;
        u = new xt5(0, 0, 0, objArr, objArr);
    }

    public xt5(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.o = objArr;
        this.p = i;
        this.q = objArr2;
        this.r = i2;
        this.s = i3;
    }

    @Override // defpackage.g23
    public final int b(int i, Object[] objArr) {
        Object[] objArr2 = this.o;
        int i2 = this.s;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.g23, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.q;
            if (objArr.length != 0) {
                int iH0 = pd1.h0(obj);
                while (true) {
                    int i = iH0 & this.r;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iH0 = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.g23
    public final Object[] d() {
        return this.o;
    }

    @Override // defpackage.g23
    public final int f() {
        return this.s;
    }

    @Override // defpackage.g23
    public final int g() {
        return 0;
    }

    @Override // defpackage.p23, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.p;
    }

    @Override // defpackage.g23
    public final boolean i() {
        return false;
    }

    @Override // defpackage.p23
    public final m23 m() {
        return m23.j(this.s, this.o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: o */
    public final mj7 iterator() {
        return a().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.s;
    }
}
