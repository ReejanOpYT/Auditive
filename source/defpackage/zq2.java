package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zq2 extends x20 {
    public final List o;
    public final long p;

    public zq2(long j, List list) {
        super(0L, list.size() - 1);
        this.p = j;
        this.o = list;
    }

    @Override // defpackage.i34
    public final long b() {
        a();
        return this.p + ((jr2) this.o.get((int) this.n)).p;
    }

    @Override // defpackage.i34
    public final long e() {
        a();
        jr2 jr2Var = (jr2) this.o.get((int) this.n);
        return this.p + jr2Var.p + jr2Var.n;
    }
}
