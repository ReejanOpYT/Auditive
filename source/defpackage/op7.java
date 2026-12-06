package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class op7 extends tl6 {
    public boolean d = false;
    public int e = 0;
    public final /* synthetic */ pp7 f;

    public op7(pp7 pp7Var) {
        this.f = pp7Var;
    }

    @Override // defpackage.tl6, defpackage.qp7
    public final void b() {
        if (this.d) {
            return;
        }
        this.d = true;
        qp7 qp7Var = this.f.d;
        if (qp7Var != null) {
            qp7Var.b();
        }
    }

    @Override // defpackage.qp7
    public final void c() {
        int i = this.e + 1;
        this.e = i;
        pp7 pp7Var = this.f;
        if (i == pp7Var.a.size()) {
            qp7 qp7Var = pp7Var.d;
            if (qp7Var != null) {
                qp7Var.c();
            }
            this.e = 0;
            this.d = false;
            pp7Var.e = false;
        }
    }
}
