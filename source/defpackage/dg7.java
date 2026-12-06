package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dg7 extends bg7 {
    public final e65 o;

    public dg7(e65 e65Var) {
        this.o = e65Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.n;
        this.n = i + 2;
        Object[] objArr = this.i;
        return new wl4(this.o, objArr[i], objArr[i + 1]);
    }
}
