package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oe8 implements Cloneable {
    public final pe8 i;
    public pe8 m;

    public oe8(pe8 pe8Var) {
        this.i = pe8Var;
        if (pe8Var.j()) {
            ed0.j("Default instance must be immutable.");
            throw null;
        }
        this.m = (pe8) pe8Var.i(4, null);
    }

    public final void a() {
        if (this.m.j()) {
            return;
        }
        pe8 pe8Var = (pe8) this.i.i(4, null);
        gf8.c.a(pe8Var.getClass()).c(pe8Var, this.m);
        this.m = pe8Var;
    }

    public final pe8 b() {
        boolean zJ = this.m.j();
        pe8 pe8Var = this.m;
        if (zJ) {
            pe8Var.getClass();
            gf8.c.a(pe8Var.getClass()).h(pe8Var);
            pe8Var.k();
            pe8Var = this.m;
        }
        pe8Var.getClass();
        boolean z = true;
        byte bByteValue = ((Byte) pe8Var.i(1, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                z = false;
            } else {
                boolean zG = gf8.c.a(pe8Var.getClass()).g(pe8Var);
                pe8Var.i(2, true == zG ? pe8Var : null);
                z = zG;
            }
        }
        if (z) {
            return pe8Var;
        }
        throw new dq0("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final Object clone() {
        oe8 oe8Var = (oe8) this.i.i(5, null);
        boolean zJ = this.m.j();
        pe8 pe8Var = this.m;
        if (zJ) {
            pe8Var.getClass();
            gf8.c.a(pe8Var.getClass()).h(pe8Var);
            pe8Var.k();
            pe8Var = this.m;
        }
        oe8Var.m = pe8Var;
        return oe8Var;
    }
}
