package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class wo0 implements s72 {
    public final /* synthetic */ c90 i;
    public final /* synthetic */ int m;

    public wo0(c90 c90Var, int i) {
        this.i = c90Var;
        this.m = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        if (defpackage.dj6.w(r0) == r4) goto L21;
     */
    @Override // defpackage.s72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, defpackage.cy0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.vo0
            if (r0 == 0) goto L13
            r0 = r7
            vo0 r0 = (defpackage.vo0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            vo0 r0 = new vo0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.i
            int r1 = r0.n
            r2 = 2
            r3 = 1
            vz0 r4 = defpackage.vz0.i
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.mt.R(r7)
            goto L53
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r5)
            r5 = 0
            return r5
        L31:
            defpackage.mt.R(r7)
            goto L4a
        L35:
            defpackage.mt.R(r7)
            z23 r7 = new z23
            int r1 = r5.m
            r7.<init>(r1, r6)
            r0.n = r3
            c90 r5 = r5.i
            java.lang.Object r5 = r5.i(r0, r7)
            if (r5 != r4) goto L4a
            goto L52
        L4a:
            r0.n = r2
            java.lang.Object r5 = defpackage.dj6.w(r0)
            if (r5 != r4) goto L53
        L52:
            return r4
        L53:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wo0.emit(java.lang.Object, cy0):java.lang.Object");
    }
}
