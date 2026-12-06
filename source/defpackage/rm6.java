package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rm6 implements j02 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public l02 f;
    public ae7 g;

    public rm6(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.j02
    public final void a() {
    }

    @Override // defpackage.j02
    public final int d(k02 k02Var, y62 y62Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            lo0.i();
            return 0;
        }
        ae7 ae7Var = this.g;
        ae7Var.getClass();
        int iC = ae7Var.c(k02Var, 1024, true);
        if (iC != -1) {
            this.d += iC;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // defpackage.j02
    public final boolean f(k02 k02Var) {
        int i = this.b;
        int i2 = this.a;
        l5.j((i2 == -1 || i == -1) ? false : true);
        y35 y35Var = new y35(i);
        ((l71) k02Var).g(y35Var.a, 0, i, false);
        return y35Var.z() == i2;
    }

    @Override // defpackage.j02
    public final void g(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // defpackage.j02
    public final void j(l02 l02Var) {
        this.f = l02Var;
        ae7 ae7VarF = l02Var.F(1024, 4);
        this.g = ae7VarF;
        oc2 oc2Var = new oc2();
        oc2Var.j = this.c;
        oc2Var.E = 1;
        oc2Var.F = 1;
        ae7VarF.d(new pc2(oc2Var));
        this.f.v();
        this.f.H(new xm6());
        this.e = (byte) 1;
    }
}
