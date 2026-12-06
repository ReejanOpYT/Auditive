package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mq6 extends ou6 {
    public z55 c;
    public int d;

    public mq6(long j, z55 z55Var) {
        super(j);
        this.c = z55Var;
    }

    @Override // defpackage.ou6
    public final void a(ou6 ou6Var) {
        ou6Var.getClass();
        mq6 mq6Var = (mq6) ou6Var;
        synchronized (o90.w) {
            this.c = mq6Var.c;
            this.d = mq6Var.d;
        }
    }

    @Override // defpackage.ou6
    public final ou6 b(long j) {
        return new mq6(j, this.c);
    }
}
