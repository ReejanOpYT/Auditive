package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ns7 {
    public final xs7 a;
    public c73[] b;

    public ns7() {
        this(new xs7((xs7) null));
    }

    public final void a() {
        c73[] c73VarArr = this.b;
        if (c73VarArr != null) {
            c73 c73VarG = c73VarArr[0];
            c73 c73VarG2 = c73VarArr[1];
            xs7 xs7Var = this.a;
            if (c73VarG2 == null) {
                c73VarG2 = xs7Var.a.g(2);
            }
            if (c73VarG == null) {
                c73VarG = xs7Var.a.g(1);
            }
            g(c73.a(c73VarG, c73VarG2));
            c73 c73Var = this.b[jl6.f(16)];
            if (c73Var != null) {
                f(c73Var);
            }
            c73 c73Var2 = this.b[jl6.f(32)];
            if (c73Var2 != null) {
                d(c73Var2);
            }
            c73 c73Var3 = this.b[jl6.f(64)];
            if (c73Var3 != null) {
                h(c73Var3);
            }
        }
    }

    public abstract xs7 b();

    public void c(int i, c73 c73Var) {
        if (this.b == null) {
            this.b = new c73[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[jl6.f(i2)] = c73Var;
            }
        }
    }

    public abstract void d(c73 c73Var);

    public abstract void e(c73 c73Var);

    public abstract void f(c73 c73Var);

    public abstract void g(c73 c73Var);

    public abstract void h(c73 c73Var);

    public ns7(xs7 xs7Var) {
        this.a = xs7Var;
    }
}
