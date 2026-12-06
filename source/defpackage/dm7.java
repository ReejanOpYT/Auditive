package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dm7 implements f76 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;

    public dm7(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    @Override // defpackage.f76
    public final long b(long j) {
        return this.a[nl7.f(this.b, j, true)];
    }

    @Override // defpackage.f76
    public final long c() {
        return this.d;
    }

    @Override // defpackage.b76
    public final boolean e() {
        return true;
    }

    @Override // defpackage.b76
    public final a76 h(long j) {
        long[] jArr = this.a;
        int iF = nl7.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.b;
        d76 d76Var = new d76(j2, jArr2[iF]);
        if (j2 >= j || iF == jArr.length - 1) {
            return new a76(d76Var, d76Var);
        }
        int i = iF + 1;
        return new a76(d76Var, new d76(jArr[i], jArr2[i]));
    }

    @Override // defpackage.b76
    public final long i() {
        return this.c;
    }
}
