package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class zu implements fu6 {
    public final List i;
    public final uh7 m;
    public final sf2 n;
    public final r35 o;
    public boolean p = true;

    public zu(List list, Object obj, uh7 uh7Var, q84 q84Var, sf2 sf2Var, vf vfVar) {
        this.i = list;
        this.m = uh7Var;
        this.n = sf2Var;
        this.o = jm6.k(obj);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0095 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:35:0x0095, B:21:0x0047, B:23:0x004c, B:27:0x0072, B:33:0x008b), top: B:40:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0095 -> B:36:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.dy0 r13) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu.a(dy0):java.lang.Object");
    }

    @Override // defpackage.fu6
    public final Object getValue() {
        return this.o.getValue();
    }
}
