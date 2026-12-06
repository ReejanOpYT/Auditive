package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class in6 extends pa3 {
    public bt6 m;
    public long n;
    public long o;
    public boolean p;
    public final r35 q;

    public in6(bt6 bt6Var) {
        super((byte) 1);
        this.m = bt6Var;
        this.n = -9223372034707292160L;
        this.o = fw0.b(0, 0, 0, 0, 15);
        this.q = jm6.k(null);
    }

    @Override // defpackage.pa3, defpackage.ci3
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final e24 mo20measure3p2s80s(f24 f24Var, z14 z14Var, long j) {
        a75 a75VarT;
        gn6 gn6Var;
        long jD;
        gn6 gn6Var2;
        if (f24Var.M()) {
            this.o = j;
            this.p = true;
            a75VarT = z14Var.t(j);
        } else {
            a75VarT = z14Var.t(this.p ? this.o : j);
        }
        a75 a75Var = a75VarT;
        char c = ' ';
        long j2 = (((long) a75Var.m) & 4294967295L) | (((long) a75Var.i) << 32);
        if (f24Var.M()) {
            this.n = j2;
            c = ' ';
            jD = j2;
            j2 = jD;
        } else {
            long j3 = !j83.a(this.n, -9223372034707292160L) ? this.n : j2;
            r35 r35Var = this.q;
            gn6 gn6Var3 = (gn6) r35Var.getValue();
            if (gn6Var3 != null) {
                uj ujVar = gn6Var3.a;
                boolean z = (j83.a(j3, ((j83) ujVar.d()).a) || ujVar.e()) ? false : true;
                if (!j83.a(j3, ((j83) ujVar.e.getValue()).a) || z) {
                    gn6Var3.b = ((j83) ujVar.d()).a;
                    gn6Var2 = gn6Var3;
                    ua3.Y(getCoroutineScope(), null, null, new oo1(gn6Var2, j3, this, null, (byte) 3), 3);
                } else {
                    gn6Var2 = gn6Var3;
                }
                gn6Var = gn6Var2;
            } else {
                long j4 = j3;
                gn6Var = new gn6(new uj(new j83(j4), u14.c0, new j83(4294967297L), 8), j4);
            }
            r35Var.setValue(gn6Var);
            jD = fw0.d(j, ((j83) gn6Var.a.d()).a);
        }
        int i = (int) (jD >> c);
        int i2 = (int) (jD & 4294967295L);
        return f24Var.y(i, i2, qt1.i, new hn6(this, j2, i, i2, f24Var, a75Var));
    }

    @Override // defpackage.le4
    public final void onAttach() {
        super.onAttach();
        this.n = -9223372034707292160L;
        this.p = false;
    }

    @Override // defpackage.le4
    public final void onReset() {
        super.onReset();
        this.q.setValue(null);
    }
}
