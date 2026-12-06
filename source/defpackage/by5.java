package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class by5 extends c1 {
    public int n;
    public int o;
    public final /* synthetic */ cy5 p;

    public by5(cy5 cy5Var) {
        this.p = cy5Var;
        this.n = cy5Var.o;
        this.o = cy5Var.n;
    }

    @Override // defpackage.c1
    public final void a() {
        int i = this.n;
        if (i == 0) {
            this.i = (byte) 2;
            return;
        }
        cy5 cy5Var = this.p;
        Object[] objArr = cy5Var.i;
        int i2 = this.o;
        this.m = objArr[i2];
        this.i = (byte) 1;
        this.o = (i2 + 1) % cy5Var.m;
        this.n = i - 1;
    }
}
