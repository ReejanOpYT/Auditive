package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pm6 {
    public final cn4 a = new cn4();
    public final az5 b = new az5((byte) 11);
    public final u72 c = new u72(new si(2, null, 4), (byte) 1);

    public pm6(String str) {
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.i).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [pm6] */
    /* JADX WARN: Type inference failed for: r6v1, types: [an4] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [an4] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.sf2 r7, defpackage.dy0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.nm6
            if (r0 == 0) goto L13
            r0 = r8
            nm6 r0 = (defpackage.nm6) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            nm6 r0 = new nm6
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.n
            int r1 = r0.p
            r2 = 2
            r3 = 1
            r4 = 0
            vz0 r5 = defpackage.vz0.i
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L31
            java.lang.Object r6 = r0.i
            an4 r6 = (defpackage.an4) r6
            defpackage.mt.R(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r6)
            return r4
        L37:
            cn4 r6 = r0.m
            java.lang.Object r7 = r0.i
            sf2 r7 = (defpackage.sf2) r7
            defpackage.mt.R(r8)
            goto L53
        L41:
            defpackage.mt.R(r8)
            r0.i = r7
            cn4 r6 = r6.a
            r0.m = r6
            r0.p = r3
            java.lang.Object r8 = r6.c(r0)
            if (r8 != r5) goto L53
            goto L5f
        L53:
            r0.i = r6     // Catch: java.lang.Throwable -> L2f
            r0.m = r4     // Catch: java.lang.Throwable -> L2f
            r0.p = r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r5) goto L60
        L5f:
            return r5
        L60:
            r6.e(r4)
            return r8
        L64:
            r6.e(r4)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm6.b(sf2, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(gg2 gg2Var, dy0 dy0Var) throws Throwable {
        om6 om6Var;
        cn4 cn4Var;
        boolean z;
        Throwable th;
        if (dy0Var instanceof om6) {
            om6Var = (om6) dy0Var;
            int i = om6Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                om6Var.p = i - Integer.MIN_VALUE;
            } else {
                om6Var = new om6(this, dy0Var);
            }
        } else {
            om6Var = new om6(this, dy0Var);
        }
        Object obj = om6Var.n;
        int i2 = om6Var.p;
        if (i2 != 0) {
            if (i2 != 1) {
                ed0.l("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = om6Var.m;
            cn4Var = om6Var.i;
            try {
                mt.R(obj);
                if (z) {
                    cn4Var.e(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    cn4Var.e(null);
                }
                throw th;
            }
        }
        mt.R(obj);
        cn4 cn4Var2 = this.a;
        boolean zTryLock = cn4Var2.tryLock();
        try {
            Object objValueOf = Boolean.valueOf(zTryLock);
            om6Var.i = cn4Var2;
            om6Var.m = zTryLock;
            om6Var.p = 1;
            Object objInvoke = gg2Var.invoke(objValueOf, om6Var);
            Object obj2 = vz0.i;
            if (objInvoke == obj2) {
                return obj2;
            }
            cn4Var = cn4Var2;
            z = zTryLock;
            obj = objInvoke;
            if (z) {
                cn4Var.e(null);
            }
            return obj;
        } catch (Throwable th3) {
            cn4Var = cn4Var2;
            z = zTryLock;
            th = th3;
            if (z) {
                cn4Var.e(null);
            }
            throw th;
        }
    }
}
