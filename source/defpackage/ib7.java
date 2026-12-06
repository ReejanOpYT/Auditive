package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ib7 implements oi5 {
    public final int i;

    public ib7(int i) {
        this.i = i;
    }

    @Override // defpackage.oi5
    public final long q(g83 g83Var, long j, th3 th3Var, long j2) {
        int i = (int) (j2 >> 32);
        int iD = ((g83Var.d() - i) / 2) + g83Var.a;
        if (iD < 0) {
            iD = g83Var.a;
        } else if (iD + i > ((int) (j >> 32))) {
            iD = g83Var.c - i;
        }
        int i2 = g83Var.b - ((int) (j2 & 4294967295L));
        int i3 = this.i;
        int i4 = i2 - i3;
        if (i4 < 0) {
            i4 = g83Var.d + i3;
        }
        return (((long) iD) << 32) | (((long) i4) & 4294967295L);
    }
}
