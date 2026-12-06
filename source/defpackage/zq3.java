package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class zq3 extends ep7 {
    public static final rd2 c = new rd2((byte) 1);
    public final es6 b = new es6(0);

    @Override // defpackage.ep7
    public final void d() {
        es6 es6Var = this.b;
        if (es6Var.d() > 0) {
            es6Var.e(0).getClass();
            cr4.a();
            return;
        }
        int i = es6Var.o;
        Object[] objArr = es6Var.n;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        es6Var.o = 0;
        es6Var.i = false;
    }
}
