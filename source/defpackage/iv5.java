package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class iv5 extends kv5 implements k31 {
    public final l76 q;

    public iv5(pc2 pc2Var, m23 m23Var, l76 l76Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(pc2Var, m23Var, l76Var, arrayList, arrayList2, arrayList3);
        this.q = l76Var;
    }

    @Override // defpackage.k31
    public final long b(long j) {
        return this.q.g(j);
    }

    @Override // defpackage.k31
    public final long c(long j, long j2) {
        return this.q.e(j, j2);
    }

    @Override // defpackage.kv5
    public final k31 d() {
        return this;
    }

    @Override // defpackage.k31
    public final long e(long j, long j2) {
        return this.q.c(j, j2);
    }

    @Override // defpackage.k31
    public final long h(long j, long j2) {
        l76 l76Var = this.q;
        if (l76Var.f != null) {
            return -9223372036854775807L;
        }
        long jB = l76Var.b(j, j2) + l76Var.c(j, j2);
        return (l76Var.e(jB, j) + l76Var.g(jB)) - l76Var.i;
    }

    @Override // defpackage.k31
    public final wo5 i(long j) {
        return this.q.h(this, j);
    }

    @Override // defpackage.k31
    public final long o(long j, long j2) {
        return this.q.f(j, j2);
    }

    @Override // defpackage.k31
    public final boolean r() {
        return this.q.i();
    }

    @Override // defpackage.k31
    public final long s() {
        return this.q.d;
    }

    @Override // defpackage.k31
    public final long x(long j) {
        return this.q.d(j);
    }

    @Override // defpackage.k31
    public final long y(long j, long j2) {
        return this.q.b(j, j2);
    }
}
