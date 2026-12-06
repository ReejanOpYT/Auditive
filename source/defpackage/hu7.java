package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hu7 implements jr4 {
    public final /* synthetic */ ml4 i;
    public final /* synthetic */ uj m;

    public hu7(ml4 ml4Var, uj ujVar) {
        this.i = ml4Var;
        this.m = ujVar;
    }

    @Override // defpackage.jr4
    public final long b0(long j, long j2, int i) {
        int i2 = (int) (4294967295L & j2);
        if (Float.intBitsToFloat(i2) == 0.0f) {
            return 0L;
        }
        n35 n35Var = (n35) this.i;
        n35Var.l(zc1.l((Float.intBitsToFloat(i2) * 0.3f) + n35Var.k(), -32.0f, 32.0f));
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        if (defpackage.uj.a(r8.m, r2, r3, null, r5, 12) == r7) goto L25;
     */
    @Override // defpackage.jr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d0(long r9, long r11, defpackage.cy0 r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof defpackage.gu7
            if (r0 == 0) goto L14
            r0 = r13
            gu7 r0 = (defpackage.gu7) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.p = r1
        L12:
            r5 = r0
            goto L1c
        L14:
            gu7 r0 = new gu7
            dy0 r13 = (defpackage.dy0) r13
            r0.<init>(r8, r13)
            goto L12
        L1c:
            java.lang.Object r13 = r5.n
            int r0 = r5.p
            r1 = 0
            r2 = 2
            r3 = 1
            r4 = 0
            ml4 r6 = r8.i
            vz0 r7 = defpackage.vz0.i
            if (r0 == 0) goto L40
            if (r0 == r3) goto L38
            if (r0 != r2) goto L32
            defpackage.mt.R(r13)
            goto L8d
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r8)
            return r1
        L38:
            long r11 = r5.m
            long r9 = r5.i
            defpackage.mt.R(r13)
            goto L67
        L40:
            defpackage.mt.R(r13)
            r13 = r6
            n35 r13 = (defpackage.n35) r13
            float r0 = r13.k()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L4f
            goto L8d
        L4f:
            float r13 = r13.k()
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r13)
            r5.i = r9
            r5.m = r11
            r5.p = r3
            uj r13 = r8.m
            java.lang.Object r13 = r13.f(r5, r0)
            if (r13 != r7) goto L67
            goto L8c
        L67:
            n35 r6 = (defpackage.n35) r6
            r6.l(r4)
            r13 = r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r4)
            r0 = 1128792064(0x43480000, float:200.0)
            r3 = 4
            r4 = 1056964608(0x3f000000, float:0.5)
            bt6 r3 = defpackage.b70.x(r4, r0, r1, r3)
            r5.i = r9
            r5.m = r11
            r5.p = r13
            uj r1 = r8.m
            r4 = 0
            r6 = 12
            java.lang.Object r8 = defpackage.uj.a(r1, r2, r3, r4, r5, r6)
            if (r8 != r7) goto L8d
        L8c:
            return r7
        L8d:
            in7 r8 = new in7
            r9 = 0
            r8.<init>(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu7.d0(long, long, cy0):java.lang.Object");
    }
}
