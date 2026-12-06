package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zf7 extends j1 {
    public int n;
    public Object[] o;
    public boolean p;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public zf7(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.n = i3;
        Object[] objArr2 = new Object[i3];
        this.o = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.p = r5;
        objArr2[0] = objArr;
        b(i - r5, 1);
    }

    public final Object a() {
        int i = this.i & 31;
        Object obj = this.o[this.n - 1];
        obj.getClass();
        return ((Object[]) obj)[i];
    }

    public final void b(int i, int i2) {
        int i3 = (this.n - i2) * 5;
        while (i2 < this.n) {
            Object[] objArr = this.o;
            Object obj = objArr[i2 - 1];
            obj.getClass();
            objArr[i2] = ((Object[]) obj)[dj6.j(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final void c(int i) {
        int i2 = 0;
        while (dj6.j(this.i, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            b(this.i, ((this.n - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        Object objA = a();
        int i = this.i + 1;
        this.i = i;
        if (i == this.m) {
            this.p = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            hs6.l();
            return null;
        }
        this.i--;
        if (this.p) {
            this.p = false;
            return a();
        }
        c(31);
        return a();
    }
}
