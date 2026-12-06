package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class cf7 {
    public final fh7 a;
    public final r35 b = jm6.k(null);
    public final /* synthetic */ jf7 c;

    public cf7(jf7 jf7Var, fh7 fh7Var, String str) {
        this.c = jf7Var;
        this.a = fh7Var;
    }

    public final bf7 a(sf2 sf2Var, Object obj, ol olVar, sf2 sf2Var2) {
        r35 r35Var = this.b;
        bf7 bf7Var = (bf7) r35Var.getValue();
        jf7 jf7Var = this.c;
        if (bf7Var == null) {
            Object objInvoke = sf2Var2.invoke(jf7Var.c());
            Object objInvoke2 = sf2Var2.invoke(jf7Var.c());
            fh7 fh7Var = this.a;
            ol olVar2 = (ol) fh7Var.a.invoke(objInvoke2);
            olVar2.d();
            gf7 gf7Var = new gf7(jf7Var, objInvoke, olVar2, fh7Var);
            bf7Var = new bf7(this, gf7Var, sf2Var, sf2Var2);
            r35Var.setValue(bf7Var);
            jf7Var.j.add(gf7Var);
        }
        bf7Var.n = sf2Var2;
        bf7Var.m = sf2Var;
        bf7Var.a(jf7Var.f(), obj, olVar);
        return bf7Var;
    }
}
