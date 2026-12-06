package defpackage;

import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h85 extends h2 {
    @Override // defpackage.uo5
    public final int e(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // defpackage.uo5
    public final long g(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // defpackage.uo5
    public final long h(long j) {
        return ThreadLocalRandom.current().nextLong(0L, j);
    }
}
