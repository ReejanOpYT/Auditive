package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class gr1 extends pm5 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr1(qf2 qf2Var, byte b) {
        super(qf2Var);
        this.b = b;
    }

    @Override // defpackage.pm5
    public final sm5 a(Object obj) {
        switch (this.b) {
            case 0:
                return new sm5(this, obj, obj == null, y06.G, null, true);
            default:
                return new sm5(this, obj, obj == null, null, null, false);
        }
    }
}
