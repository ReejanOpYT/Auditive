package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y50 implements j02 {
    public final /* synthetic */ byte a;
    public final j02 b;

    public y50(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new rm6(35152, 2, "image/png");
                break;
            default:
                this.b = new rm6(16973, 2, "image/bmp");
                break;
        }
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // defpackage.j02
    public final void a() {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                this.b.a();
                break;
        }
    }

    @Override // defpackage.j02
    public final int d(k02 k02Var, y62 y62Var) {
        byte b = this.a;
        j02 j02Var = this.b;
        switch (b) {
            case 0:
                return ((rm6) j02Var).d(k02Var, y62Var);
            case 1:
                return ((rm6) j02Var).d(k02Var, y62Var);
            default:
                return j02Var.d(k02Var, y62Var);
        }
    }

    @Override // defpackage.j02
    public final boolean f(k02 k02Var) {
        byte b = this.a;
        j02 j02Var = this.b;
        switch (b) {
            case 0:
                return ((rm6) j02Var).f(k02Var);
            case 1:
                return ((rm6) j02Var).f(k02Var);
            default:
                return j02Var.f(k02Var);
        }
    }

    @Override // defpackage.j02
    public final void g(long j, long j2) {
        byte b = this.a;
        j02 j02Var = this.b;
        switch (b) {
            case 0:
                ((rm6) j02Var).g(j, j2);
                break;
            case 1:
                ((rm6) j02Var).g(j, j2);
                break;
            default:
                j02Var.g(j, j2);
                break;
        }
    }

    @Override // defpackage.j02
    public final void j(l02 l02Var) {
        byte b = this.a;
        j02 j02Var = this.b;
        switch (b) {
            case 0:
                ((rm6) j02Var).j(l02Var);
                break;
            case 1:
                ((rm6) j02Var).j(l02Var);
                break;
            default:
                j02Var.j(l02Var);
                break;
        }
    }

    public y50(int i) {
        this.a = (byte) 2;
        if ((i & 1) != 0) {
            this.b = new rm6(65496, 2, "image/jpeg");
        } else {
            this.b = new tc3();
        }
    }
}
