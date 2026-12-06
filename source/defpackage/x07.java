package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x07 implements om0, n78 {
    public static final /* synthetic */ x07 m = new x07(5);
    public static final /* synthetic */ x07 n = new x07(6);
    public final /* synthetic */ byte i;

    public /* synthetic */ x07(byte b) {
        this.i = b;
    }

    @Override // defpackage.n78
    public Object a() {
        switch (this.i) {
            case 5:
                throw new IllegalStateException();
            default:
                rt3 rt3Var = u28.v;
                rt3 rt3Var2 = mg0.l;
                fd1.l();
                mg0 mg0Var = mg0.n;
                fd1.o(mg0Var);
                fd1.l();
                return mg0Var.e.i;
        }
    }

    @Override // defpackage.om0
    public long b() {
        return System.currentTimeMillis();
    }
}
