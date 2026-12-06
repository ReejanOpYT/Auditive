package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class bq0 implements cy0 {
    public static final bq0 m = new bq0(0);
    public static final bq0 n = new bq0(1);
    public final /* synthetic */ byte i;

    public /* synthetic */ bq0(byte b) {
        this.i = b;
    }

    private final void b(Object obj) {
    }

    private final void c(Object obj) {
    }

    @Override // defpackage.cy0
    public final lz0 getContext() {
        byte b = this.i;
        mt1 mt1Var = mt1.i;
        switch (b) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return mt1Var;
        }
    }

    @Override // defpackage.cy0
    public final void resumeWith(Object obj) {
        switch (this.i) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return;
        }
    }

    public String toString() {
        switch (this.i) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }
}
