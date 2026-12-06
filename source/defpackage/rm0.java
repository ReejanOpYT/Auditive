package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rm0 implements ac0 {
    public final ac0 b;
    public final kb0 c;

    public rm0(ac0 ac0Var, kb0 kb0Var) {
        this.b = ac0Var;
        this.c = kb0Var;
    }

    @Override // defpackage.ac0
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // defpackage.ac0
    public final Throwable b() {
        return this.b.b();
    }

    @Override // defpackage.ac0
    public final s80 d() {
        return this.b.d();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r5.c.invoke(r0) == r4) goto L21;
     */
    @Override // defpackage.ac0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.cy0 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.qm0
            if (r0 == 0) goto L13
            r0 = r6
            qm0 r0 = (defpackage.qm0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            qm0 r0 = new qm0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.i
            int r1 = r0.n
            r2 = 2
            r3 = 1
            vz0 r4 = defpackage.vz0.i
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.mt.R(r6)
            goto L4e
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r5)
            r5 = 0
            return r5
        L31:
            defpackage.mt.R(r6)
            goto L43
        L35:
            defpackage.mt.R(r6)
            r0.n = r3
            ac0 r6 = r5.b
            java.lang.Object r6 = r6.e(r0)
            if (r6 != r4) goto L43
            goto L4d
        L43:
            r0.n = r2
            kb0 r5 = r5.c
            java.lang.Object r5 = r5.invoke(r0)
            if (r5 != r4) goto L4e
        L4d:
            return r4
        L4e:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm0.e(cy0):java.lang.Object");
    }

    @Override // defpackage.ac0
    public final Object f(cy0 cy0Var) {
        return this.b.f(cy0Var);
    }

    @Override // defpackage.ac0
    public final boolean i() {
        return this.b.i();
    }
}
