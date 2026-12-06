package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mr4 {
    public qr4 a;
    public qr4 b;
    public qf2 c = new pi3(this, 14);
    public uz0 d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r8, long r10, defpackage.dy0 r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof defpackage.kr4
            if (r0 == 0) goto L14
            r0 = r12
            kr4 r0 = (defpackage.kr4) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.n = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            kr4 r0 = new kr4
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.i
            int r1 = r12.n
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.mt.R(r0)
            goto L6e
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            return r2
        L31:
            defpackage.mt.R(r0)
            goto L55
        L35:
            defpackage.mt.R(r0)
            qr4 r0 = r7.a
            if (r0 == 0) goto L41
            qr4 r0 = r0.k0()
            goto L42
        L41:
            r0 = r2
        L42:
            r5 = 0
            vz0 r1 = defpackage.vz0.i
            if (r0 != 0) goto L5a
            qr4 r7 = r7.b
            if (r7 == 0) goto L72
            r12.n = r4
            java.lang.Object r0 = r7.d0(r8, r10, r12)
            if (r0 != r1) goto L55
            goto L6d
        L55:
            in7 r0 = (defpackage.in7) r0
            long r5 = r0.a
            goto L72
        L5a:
            qr4 r7 = r7.a
            if (r7 == 0) goto L62
            qr4 r2 = r7.k0()
        L62:
            r7 = r2
            if (r7 == 0) goto L72
            r12.n = r3
            java.lang.Object r0 = r7.d0(r8, r10, r12)
            if (r0 != r1) goto L6e
        L6d:
            return r1
        L6e:
            in7 r0 = (defpackage.in7) r0
            long r5 = r0.a
        L72:
            in7 r7 = new in7
            r7.<init>(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr4.a(long, long, dy0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, dy0 dy0Var) {
        lr4 lr4Var;
        long j2;
        if (dy0Var instanceof lr4) {
            lr4Var = (lr4) dy0Var;
            int i = lr4Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                lr4Var.n = i - Integer.MIN_VALUE;
            } else {
                lr4Var = new lr4(this, dy0Var);
            }
        } else {
            lr4Var = new lr4(this, dy0Var);
        }
        Object objU = lr4Var.i;
        int i2 = lr4Var.n;
        if (i2 == 0) {
            mt.R(objU);
            qr4 qr4Var = this.a;
            qr4 qr4VarK0 = qr4Var != null ? qr4Var.k0() : null;
            if (qr4VarK0 != null) {
                lr4Var.n = 1;
                objU = qr4VarK0.u(j, lr4Var);
                vz0 vz0Var = vz0.i;
                if (objU == vz0Var) {
                    return vz0Var;
                }
            } else {
                j2 = 0;
            }
            return new in7(j2);
        }
        if (i2 != 1) {
            ed0.l("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mt.R(objU);
        j2 = ((in7) objU).a;
        return new in7(j2);
    }

    public final uz0 c() {
        uz0 uz0Var = (uz0) this.c.b();
        if (uz0Var != null) {
            return uz0Var;
        }
        ed0.l("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }
}
