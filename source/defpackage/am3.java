package defpackage;

import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class am3 {
    public final int a;
    public final TreeSet b = new TreeSet(new ph((byte) 17));
    public long c;

    public am3(long j) {
        this.a = (int) j;
    }

    public final void a(dm6 dm6Var, long j) {
        while (this.c + j > this.a && !this.b.isEmpty()) {
            em6 em6Var = (em6) this.b.first();
            synchronized (dm6Var) {
                dm6Var.k(em6Var);
            }
        }
    }

    public final void b(dm6 dm6Var, em6 em6Var) {
        this.b.add(em6Var);
        this.c += em6Var.n;
        a(dm6Var, 0L);
    }
}
