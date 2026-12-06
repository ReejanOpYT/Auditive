package defpackage;

import kotlin.time.Instant;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class s73 implements t73 {
    public final int a;
    public final long b;

    public /* synthetic */ s73(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static s73 b(k02 k02Var, y35 y35Var) {
        k02Var.d(0, y35Var.a, 8);
        y35Var.F(0);
        return new s73(y35Var.g(), y35Var.l());
    }

    public boolean a() {
        int i = this.a;
        return i == 0 || i == 1;
    }

    @Override // defpackage.t73
    public Instant toInstant() {
        Instant instant = Instant.n;
        long j = Instant.n.i;
        long j2 = this.b;
        if (j2 >= j && j2 <= Instant.o.i) {
            return i98.P(j2, this.a);
        }
        throw new oh0("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }

    public s73(long j, int i) {
        this.b = j;
        this.a = i;
    }
}
