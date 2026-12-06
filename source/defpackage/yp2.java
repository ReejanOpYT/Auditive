package defpackage;

import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class yp2 extends cx5 implements gg2 {
    public Iterator m;
    public int[] n;
    public int o;
    public int p;
    public boolean q;
    public /* synthetic */ Object r;
    public final /* synthetic */ zp2 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp2(zp2 zp2Var, cy0 cy0Var) {
        super(2, cy0Var);
        this.s = zp2Var;
    }

    @Override // defpackage.s20
    public final cy0 create(Object obj, cy0 cy0Var) {
        yp2 yp2Var = new yp2(this.s, cy0Var);
        yp2Var.r = obj;
        return yp2Var;
    }

    @Override // defpackage.gg2
    public final Object invoke(Object obj, Object obj2) {
        return ((yp2) create((ga6) obj, (cy0) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0032 -> B:12:0x003b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0043 -> B:18:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.s20
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.r
            ga6 r0 = (defpackage.ga6) r0
            boolean r1 = r9.q
            zp2 r2 = r9.s
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 != r4) goto L1b
            int r1 = r9.p
            int r5 = r9.o
            int[] r6 = r9.n
            java.util.Iterator r7 = r9.m
            defpackage.mt.R(r10)
            r10 = r7
            goto L5c
        L1b:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ed0.l(r9)
            r9 = 0
            return r9
        L22:
            defpackage.mt.R(r10)
            java.util.ArrayList r10 = r2.a
            java.util.Iterator r10 = r10.iterator()
            r1 = r3
        L2c:
            boolean r5 = r10.hasNext()
            if (r5 == 0) goto L63
            java.lang.Object r5 = r10.next()
            int[] r5 = (int[]) r5
            r6 = r5
            r5 = r1
            r1 = r3
        L3b:
            int r7 = r6.length
            if (r1 >= r7) goto L61
            int r7 = r2.a(r5)
            r8 = -1
            if (r7 == r8) goto L5c
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r5)
            r9.r = r0
            r9.m = r10
            r9.n = r6
            r9.o = r5
            r9.p = r1
            r9.q = r4
            r0.c(r9, r2)
            vz0 r9 = defpackage.vz0.i
            return r9
        L5c:
            int r1 = r1 + 6
            int r5 = r5 + 6
            goto L3b
        L61:
            r1 = r5
            goto L2c
        L63:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
