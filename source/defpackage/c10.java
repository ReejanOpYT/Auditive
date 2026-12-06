package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class c10 extends le4 {
    public a97 i;
    public final /* synthetic */ d10 m;

    public c10(d10 d10Var) {
        this.m = d10Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.le4
    public final void onAttach() {
        d10 d10Var = this.m;
        d10Var.a = this;
        if (d10Var.b != null) {
            r rVar = new r(this, d10Var, (byte) 10);
            ki3 ki3VarJ = nb1.J(this);
            int i = ki3VarJ.m;
            vr5 rectManager = ((ae) ni3.a(ki3VarJ)).getRectManager();
            b97 b97Var = rectManager.d;
            b97Var.getClass();
            pl4 pl4Var = b97Var.a;
            a97 a97Var = new a97(b97Var, i, this, rVar);
            Object objB = pl4Var.b(i);
            if (objB == null) {
                pl4Var.i(i, a97Var);
                objB = a97Var;
            }
            a97 a97Var2 = (a97) objB;
            if (a97Var2 != a97Var) {
                while (true) {
                    a97 a97Var3 = a97Var2.d;
                    if (a97Var3 == null) {
                        break;
                    } else {
                        a97Var2 = a97Var3;
                    }
                }
                a97Var2.d = a97Var;
            }
            ki3 ki3VarJ2 = nb1.J(getNode());
            if (ki3VarJ2.r != -4) {
                ie2 ie2Var = rectManager.c;
                int iD = rectManager.d(ki3VarJ2);
                long[] jArr = (long[]) ie2Var.n;
                int i2 = iD + 2;
                jArr[i2] = (jArr[i2] & 8070450532247928831L) | (-8070450532247928832L);
            }
            rectManager.f = true;
            rectManager.j();
            this.i = a97Var;
        }
    }

    @Override // defpackage.le4
    public final void onDetach() {
        d10 d10Var = this.m;
        if (d10Var.a == this) {
            d10Var.a = null;
        }
        a97 a97Var = this.i;
        if (a97Var != null) {
            a97Var.b();
        }
        this.i = null;
    }
}
