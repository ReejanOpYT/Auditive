package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m27 {
    public z02[] a;
    public boolean b;
    public short c;
    public Object d;

    public static m27 b() {
        m27 m27Var = new m27();
        m27Var.b = true;
        m27Var.c = (short) 0;
        return m27Var;
    }

    public m27 a() {
        if (!(((pu5) this.d) != null)) {
            ed0.j("execute parameter required");
            return null;
        }
        z02[] z02VarArr = this.a;
        boolean z = this.b;
        short s = this.c;
        m27 m27Var = new m27();
        m27Var.d = this;
        m27Var.a = z02VarArr;
        boolean z2 = false;
        if (z02VarArr != null && z) {
            z2 = true;
        }
        m27Var.b = z2;
        m27Var.c = s;
        return m27Var;
    }
}
