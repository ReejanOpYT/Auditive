package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class my1 implements ec5 {
    public my1 i;
    public my1 m;

    public final void a() {
        my1 my1Var = this.m;
        if (my1Var != null) {
            my1Var.a();
        }
    }

    public final void b() {
        my1 my1Var = this.m;
        if (my1Var != null) {
            my1Var.b();
        }
    }

    public final void c() {
        my1 my1Var = this.i;
        if (my1Var != null) {
            my1Var.c();
        }
    }

    @Override // defpackage.ec5
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.i = (my1) obj;
            return;
        }
        if (i == 8) {
            this.m = (my1) obj;
        } else if (i == 10000 && obj != null) {
            cr4.a();
        }
    }
}
