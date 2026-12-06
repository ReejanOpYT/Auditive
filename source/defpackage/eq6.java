package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class eq6 extends ou6 {
    public int c;

    public eq6(long j, int i) {
        super(j);
        this.c = i;
    }

    @Override // defpackage.ou6
    public final void a(ou6 ou6Var) {
        ou6Var.getClass();
        this.c = ((eq6) ou6Var).c;
    }

    @Override // defpackage.ou6
    public final ou6 b(long j) {
        return new eq6(j, this.c);
    }
}
