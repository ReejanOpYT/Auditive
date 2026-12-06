package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class y83 {
    public static final AtomicReferenceFieldUpdater[] a;
    private volatile le0 acceptHandlerReference;
    private volatile le0 connectHandlerReference;
    private volatile le0 readHandlerReference;
    private volatile le0 writeHandlerReference;

    static {
        wd0 wd0Var;
        b86.m.getClass();
        b86[] b86VarArr = b86.n;
        ArrayList arrayList = new ArrayList(b86VarArr.length);
        for (b86 b86Var : b86VarArr) {
            int iOrdinal = b86Var.ordinal();
            if (iOrdinal == 0) {
                wd0Var = u83.i;
            } else if (iOrdinal == 1) {
                wd0Var = v83.i;
            } else if (iOrdinal == 2) {
                wd0Var = w83.i;
            } else {
                if (iOrdinal != 3) {
                    ed0.b();
                    return;
                }
                wd0Var = x83.i;
            }
            arrayList.add(AtomicReferenceFieldUpdater.newUpdater(y83.class, le0.class, wd0Var.getName()));
        }
        a = (AtomicReferenceFieldUpdater[]) arrayList.toArray(new AtomicReferenceFieldUpdater[0]);
    }

    public final String toString() {
        return "R " + this.readHandlerReference + " W " + this.writeHandlerReference + " C " + this.connectHandlerReference + " A " + this.acceptHandlerReference;
    }
}
