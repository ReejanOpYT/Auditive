package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fs6 extends x73 {
    public int i;
    public final /* synthetic */ es6 m;

    public fs6(es6 es6Var) {
        this.m = es6Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i < this.m.d();
    }

    @Override // defpackage.x73
    public final int nextInt() {
        int i = this.i;
        this.i = i + 1;
        return this.m.b(i);
    }
}
