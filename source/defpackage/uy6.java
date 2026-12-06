package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uy6 extends dy0 implements rg2 {
    private final int arity;

    public uy6(int i, cy0 cy0Var) {
        super(cy0Var);
        this.arity = i;
    }

    @Override // defpackage.rg2
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.s20
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        dt5.a.getClass();
        return et5.a(this);
    }
}
