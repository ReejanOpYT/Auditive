package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u80 extends j1 {
    public final /* synthetic */ byte n = 1;
    public final Object o;

    public u80(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.o = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    hs6.l();
                    return null;
                }
                int i = this.i;
                this.i = i + 1;
                return ((Object[]) obj)[i];
            default:
                if (hasNext()) {
                    this.i++;
                    return obj;
                }
                hs6.l();
                return null;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                if (!hasPrevious()) {
                    hs6.l();
                    return null;
                }
                int i = this.i - 1;
                this.i = i;
                return ((Object[]) obj)[i];
            default:
                if (hasPrevious()) {
                    this.i--;
                    return obj;
                }
                hs6.l();
                return null;
        }
    }

    public u80(Object obj, int i) {
        super(i, 1);
        this.o = obj;
    }
}
