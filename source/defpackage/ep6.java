package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ep6 {
    public final cn4 a = new cn4();
    public final r35 b = jm6.k(null);

    public static Object b(ep6 ep6Var, String str, String str2, uy6 uy6Var, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        boolean z = (i & 4) == 0;
        xo6 xo6Var = str2 == null ? xo6.i : xo6.m;
        ep6Var.getClass();
        return ep6Var.a(new cp6(str, str2, z, xo6Var), uy6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r9 == r6) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [ep6] */
    /* JADX WARN: Type inference failed for: r7v1, types: [an4] */
    /* JADX WARN: Type inference failed for: r7v4, types: [an4] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.cp6 r8, defpackage.dy0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.dp6
            if (r0 == 0) goto L13
            r0 = r9
            dp6 r0 = (defpackage.dp6) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            dp6 r0 = new dp6
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.n
            int r1 = r0.p
            r35 r2 = r7.b
            r3 = 2
            r4 = 1
            r5 = 0
            vz0 r6 = defpackage.vz0.i
            if (r1 == 0) goto L3f
            if (r1 == r4) goto L37
            if (r1 != r3) goto L31
            an4 r7 = r0.m
            defpackage.mt.R(r9)     // Catch: java.lang.Throwable -> L2f
            goto L72
        L2f:
            r8 = move-exception
            goto L7b
        L31:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            return r5
        L37:
            an4 r7 = r0.m
            cp6 r8 = r0.i
            defpackage.mt.R(r9)
            goto L51
        L3f:
            defpackage.mt.R(r9)
            r0.i = r8
            cn4 r7 = r7.a
            r0.m = r7
            r0.p = r4
            java.lang.Object r9 = r7.c(r0)
            if (r9 != r6) goto L51
            goto L71
        L51:
            r0.i = r8     // Catch: java.lang.Throwable -> L2f
            r0.m = r7     // Catch: java.lang.Throwable -> L2f
            r0.p = r3     // Catch: java.lang.Throwable -> L2f
            me0 r9 = new me0     // Catch: java.lang.Throwable -> L2f
            cy0 r0 = defpackage.zc1.I(r0)     // Catch: java.lang.Throwable -> L2f
            r9.<init>(r4, r0)     // Catch: java.lang.Throwable -> L2f
            r9.t()     // Catch: java.lang.Throwable -> L2f
            bp6 r0 = new bp6     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L2f
            r2.setValue(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r9 = r9.r()     // Catch: java.lang.Throwable -> L2f
            if (r9 != r6) goto L72
        L71:
            return r6
        L72:
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L79
            r7.e(r5)
            return r9
        L79:
            r8 = move-exception
            goto L7f
        L7b:
            r2.setValue(r5)     // Catch: java.lang.Throwable -> L79
            throw r8     // Catch: java.lang.Throwable -> L79
        L7f:
            r7.e(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ep6.a(cp6, dy0):java.lang.Object");
    }
}
