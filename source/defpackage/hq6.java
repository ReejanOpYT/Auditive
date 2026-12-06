package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hq6 extends ou6 {
    public Object c;

    public hq6(long j, Object obj) {
        super(j);
        this.c = obj;
    }

    @Override // defpackage.ou6
    public final void a(ou6 ou6Var) {
        ou6Var.getClass();
        this.c = ((hq6) ou6Var).c;
    }

    @Override // defpackage.ou6
    public final ou6 b(long j) {
        return new hq6(j, this.c);
    }
}
