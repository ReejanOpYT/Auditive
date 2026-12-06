package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d80 {
    public final qm4 a = new qm4(new e80[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.tr5 r8, defpackage.dy0 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.c80
            if (r0 == 0) goto L13
            r0 = r9
            c80 r0 = (defpackage.c80) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            c80 r0 = new c80
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.p
            int r1 = r0.r
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2e
            int r7 = r0.o
            int r8 = r0.n
            java.lang.Object[] r1 = r0.m
            tr5 r3 = r0.i
            defpackage.mt.R(r9)
            r9 = r3
            goto L63
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r7)
            r7 = 0
            return r7
        L35:
            defpackage.mt.R(r9)
            qm4 r7 = r7.a
            java.lang.Object[] r9 = r7.i
            int r7 = r7.n
            r1 = 0
            r6 = r9
            r9 = r8
            r8 = r1
            r1 = r6
        L43:
            if (r8 >= r7) goto L65
            r3 = r1[r8]
            e80 r3 = (defpackage.e80) r3
            ch r4 = new ch
            r5 = 9
            r4.<init>(r9, r5)
            r0.i = r9
            r0.m = r1
            r0.n = r8
            r0.o = r7
            r0.r = r2
            java.lang.Object r3 = defpackage.l13.l(r3, r4, r0)
            vz0 r4 = defpackage.vz0.i
            if (r3 != r4) goto L63
            return r4
        L63:
            int r8 = r8 + r2
            goto L43
        L65:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d80.a(tr5, dy0):java.lang.Object");
    }
}
