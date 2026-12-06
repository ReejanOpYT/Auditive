package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fk2 implements Cloneable {
    public final mk2 i;
    public mk2 m;

    public fk2(mk2 mk2Var) {
        this.i = mk2Var;
        if (mk2Var.g()) {
            ed0.j("Default instance must be immutable.");
            throw null;
        }
        this.m = mk2Var.i();
    }

    public final mk2 a() {
        mk2 mk2VarB = b();
        mk2VarB.getClass();
        if (mk2.f(mk2VarB, true)) {
            return mk2VarB;
        }
        throw new yi7();
    }

    public final mk2 b() {
        boolean zG = this.m.g();
        mk2 mk2Var = this.m;
        if (!zG) {
            return mk2Var;
        }
        mk2Var.getClass();
        jm5 jm5Var = jm5.c;
        jm5Var.getClass();
        jm5Var.a(mk2Var.getClass()).b(mk2Var);
        mk2Var.h();
        return this.m;
    }

    public final void c() {
        if (this.m.g()) {
            return;
        }
        mk2 mk2VarI = this.i.i();
        mk2 mk2Var = this.m;
        jm5 jm5Var = jm5.c;
        jm5Var.getClass();
        jm5Var.a(mk2VarI.getClass()).a(mk2VarI, mk2Var);
        this.m = mk2VarI;
    }

    public final Object clone() {
        fk2 fk2Var = (fk2) this.i.c(5);
        fk2Var.m = b();
        return fk2Var;
    }
}
