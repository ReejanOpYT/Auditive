package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class mp5 implements hi0 {
    public final rm0 a;
    public final rt6 b;

    public mp5(rm0 rm0Var, rt6 rt6Var) {
        this.a = rm0Var;
        this.b = rt6Var;
    }

    @Override // defpackage.hi0
    public final fc3 a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        if (r7.a.e(r0) == r6) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.dy0 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.lp5
            if (r0 == 0) goto L13
            r0 = r8
            lp5 r0 = (defpackage.lp5) r0
            int r1 = r0.p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.p = r1
            goto L18
        L13:
            lp5 r0 = new lp5
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.n
            int r1 = r0.p
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L37
            if (r1 == r3) goto L2f
            if (r1 != r2) goto L29
            defpackage.mt.R(r8)
            goto L95
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            return r4
        L2f:
            int r1 = r0.m
            java.util.Iterator r5 = r0.i
            defpackage.mt.R(r8)
            goto L6a
        L37:
            defpackage.mt.R(r8)
            rt6 r8 = r7.b
            fa6 r1 = r8.K()
            sr r1 = (defpackage.sr) r1
            java.lang.Object r1 = r1.b
            gg2 r1 = (defpackage.gg2) r1
            ga6 r1 = defpackage.ad1.B(r1)
        L4a:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L5a
            java.lang.Object r5 = r1.next()
            fc3 r5 = (defpackage.fc3) r5
            r5.e(r4)
            goto L4a
        L5a:
            fa6 r8 = r8.K()
            sr r8 = (defpackage.sr) r8
            java.lang.Object r8 = r8.b
            gg2 r8 = (defpackage.gg2) r8
            ga6 r8 = defpackage.ad1.B(r8)
            r1 = 0
            r5 = r8
        L6a:
            boolean r8 = r5.hasNext()
            vz0 r6 = defpackage.vz0.i
            if (r8 == 0) goto L88
            java.lang.Object r8 = r5.next()
            fc3 r8 = (defpackage.fc3) r8
            r8.e(r4)
            r0.i = r5
            r0.m = r1
            r0.p = r3
            java.lang.Object r8 = r8.d0(r0)
            if (r8 != r6) goto L6a
            goto L94
        L88:
            r0.i = r4
            r0.p = r2
            rm0 r7 = r7.a
            java.lang.Object r7 = r7.e(r0)
            if (r7 != r6) goto L95
        L94:
            return r6
        L95:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp5.b(dy0):java.lang.Object");
    }
}
