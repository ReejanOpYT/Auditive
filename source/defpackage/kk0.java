package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class kk0 implements b76 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public kk0(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    @Override // defpackage.b76
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        long[] jArr = this.e;
        int iF = nl7.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.c;
        d76 d76Var = new d76(j2, jArr2[iF]);
        if (j2 >= j || iF == this.a - 1) {
            return new a76(d76Var, d76Var);
        }
        int i = iF + 1;
        return new a76(d76Var, new d76(jArr[i], jArr2[i]));
    }

    @Override // defpackage.b76
    public final long i() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
