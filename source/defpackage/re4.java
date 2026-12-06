package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class re4 implements ke4 {
    public static final int $stable = 0;
    private o73 _inspectorValues;

    public final o73 b() {
        o73 o73Var = this._inspectorValues;
        if (o73Var != null) {
            return o73Var;
        }
        o73 o73Var2 = new o73();
        o73Var2.a = dt5.a(getClass()).c();
        inspectableProperties(o73Var2);
        this._inspectorValues = o73Var2;
        return o73Var2;
    }

    public le4 create() {
        su suVar = new su();
        suVar.i = 1.0f;
        return suVar;
    }

    public final fa6 getInspectableElements() {
        return b().c;
    }

    public final String getNameFallback() {
        return b().a;
    }

    public final Object getValueOverride() {
        return b().b;
    }

    public void inspectableProperties(o73 o73Var) {
        o73Var.a = "rootModifier";
    }

    public void update(le4 le4Var) {
    }
}
