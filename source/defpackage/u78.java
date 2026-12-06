package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class u78 extends mj7 {
    public final Object m;
    public boolean n;

    public u78(Object obj) {
        super((byte) 2);
        this.m = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.n;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.n) {
            hs6.l();
            return null;
        }
        this.n = true;
        return this.m;
    }
}
