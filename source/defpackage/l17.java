package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l17 implements uz0, pq6 {
    public final r07 i;
    public final pq6 m;
    public final lz0 n;

    public l17(r07 r07Var, pq6 pq6Var, lz0 lz0Var) {
        r07Var.getClass();
        pq6Var.getClass();
        lz0Var.getClass();
        this.i = r07Var;
        this.m = pq6Var;
        this.n = lz0Var;
    }

    @Override // defpackage.fh1
    public final void a() {
        close();
    }

    @Override // defpackage.i
    public final mp5 c(oa0 oa0Var) {
        return j90.V(this, this.n.R(new qz0("cio-tls-output-loop")), oa0Var, new k17(this, null, (byte) 1));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        r07 r07Var = this.i;
        r07Var.s.e(null);
        r07Var.u.k(null);
        r07Var.n.W(new ch5(this, (byte) 29));
    }

    @Override // defpackage.uz0
    public final lz0 getCoroutineContext() {
        return this.n;
    }

    @Override // defpackage.h
    public final pv7 h(oa0 oa0Var) {
        return oe.T(this, this.n.R(new qz0("cio-tls-input-loop")), oa0Var, new k17(this, null, (byte) 0));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00af A[Catch: all -> 0x010f, PHI: r0 r1 r3 r8 r9 r10 r11
      0x00af: PHI (r0v18 int) = (r0v11 int), (r0v22 int) binds: [B:28:0x007c, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r1v18 ac0) = (r1v9 ac0), (r1v20 ac0) binds: [B:28:0x007c, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r3v10 int) = (r3v4 int), (r3v13 int) binds: [B:28:0x007c, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r8v5 int) = (r8v1 int), (r8v6 int) binds: [B:28:0x007c, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r9v5 x80) = (r9v1 x80), (r9v7 x80) binds: [B:28:0x007c, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r10v8 ??) = (r10v13 ??), (r10v14 ??) binds: [B:28:0x007c, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r11v4 java.lang.Object) = (r11v2 java.lang.Object), (r11v11 java.lang.Object) binds: [B:28:0x007c, B:34:0x00ab] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {all -> 0x010f, blocks: (B:33:0x0099, B:36:0x00af, B:38:0x00b7, B:40:0x00cf, B:50:0x0113, B:51:0x0136), top: B:83:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7 A[Catch: all -> 0x010f, TryCatch #7 {all -> 0x010f, blocks: (B:33:0x0099, B:36:0x00af, B:38:0x00b7, B:40:0x00cf, B:50:0x0113, B:51:0x0136), top: B:83:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf A[Catch: all -> 0x010f, TRY_LEAVE, TryCatch #7 {all -> 0x010f, blocks: (B:33:0x0099, B:36:0x00af, B:38:0x00b7, B:40:0x00cf, B:50:0x0113, B:51:0x0136), top: B:83:0x0099 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x004a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:75), block:B:19:0x0049 */
    /* JADX WARN: Type inference failed for: r10v0, types: [sq5] */
    /* JADX WARN: Type inference failed for: r10v1, types: [xh0, zk5] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [sq5] */
    /* JADX WARN: Type inference failed for: r10v9, types: [sq5] */
    /* JADX WARN: Type inference failed for: r13v0, types: [sq5] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [sq5] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x010b -> B:83:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(defpackage.ac0 r19, defpackage.dy0 r20) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l17.j(ac0, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098 A[Catch: all -> 0x0042, zm0 -> 0x00c5, TRY_LEAVE, TryCatch #4 {zm0 -> 0x00c5, all -> 0x0042, blocks: (B:13:0x0039, B:25:0x006d, B:29:0x008f, B:31:0x0098, B:20:0x0057), top: B:48:0x0027, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c0, code lost:
    
        if (r1.i(r2, r15) == r7) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00c0 -> B:14:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.xa0 r18, defpackage.dy0 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l17.n(xa0, dy0):java.lang.Object");
    }
}
