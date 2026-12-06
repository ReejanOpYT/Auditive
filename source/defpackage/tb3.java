package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tb3 extends mj7 {
    public boolean m;
    public final /* synthetic */ Object n;

    public tb3(Object obj) {
        super((byte) 0);
        this.n = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.m) {
            hs6.l();
            return null;
        }
        this.m = true;
        return this.n;
    }
}
