package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kc4 implements f76 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public kc4(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? nl7.J(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair a(long j, long[] jArr, long[] jArr2) {
        int iF = nl7.f(jArr, j, true);
        long j2 = jArr[iF];
        long j3 = jArr2[iF];
        int i = iF + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.f76
    public final long b(long j) {
        return nl7.J(((Long) a(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.f76
    public final long c() {
        return -1L;
    }

    @Override // defpackage.b76
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        Pair pairA = a(nl7.U(nl7.k(j, 0L, this.c)), this.b, this.a);
        d76 d76Var = new d76(nl7.J(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue());
        return new a76(d76Var, d76Var);
    }

    @Override // defpackage.b76
    public final long i() {
        return this.c;
    }
}
