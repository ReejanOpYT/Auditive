package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class go1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ int m;

    public /* synthetic */ go1(int i, byte b) {
        this.i = b;
        this.m = i;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        int i = this.m;
        switch (b) {
            case 0:
                return Float.valueOf(i / 100.0f);
            default:
                return new o35(i);
        }
    }
}
