package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cx5 extends bx5 implements rg2 {
    public final byte i;

    /* JADX WARN: Multi-variable type inference failed */
    public cx5(int i, cy0 cy0Var) {
        super(cy0Var);
        this.i = i;
    }

    @Override // defpackage.rg2
    public final int getArity() {
        return this.i;
    }

    @Override // defpackage.s20
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        dt5.a.getClass();
        return et5.a(this);
    }
}
