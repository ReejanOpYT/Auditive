package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l65 extends j1 {
    public final Object[] n;
    public final zf7 o;

    public l65(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2);
        this.n = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.o = new zf7(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            hs6.l();
            return null;
        }
        zf7 zf7Var = this.o;
        if (zf7Var.hasNext()) {
            this.i++;
            return zf7Var.next();
        }
        int i = this.i;
        this.i = i + 1;
        return this.n[i - zf7Var.m];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            hs6.l();
            return null;
        }
        int i = this.i;
        zf7 zf7Var = this.o;
        int i2 = zf7Var.m;
        if (i <= i2) {
            this.i = i - 1;
            return zf7Var.previous();
        }
        int i3 = i - 1;
        this.i = i3;
        return this.n[i3 - i2];
    }
}
