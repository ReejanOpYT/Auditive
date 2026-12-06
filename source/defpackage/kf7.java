package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kf7 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ jf7 m;

    public /* synthetic */ kf7(jf7 jf7Var, byte b) {
        this.i = b;
        this.m = jf7Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        jf7 jf7Var = this.m;
        switch (b) {
            case 0:
                return new mf7(jf7Var, (byte) 0);
            default:
                return new mf7(jf7Var, (byte) 1);
        }
    }
}
