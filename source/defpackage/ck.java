package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ck extends ig3 implements sf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck(Object obj, Object obj2, Object obj3, byte b) {
        super(1);
        this.m = b;
        this.n = obj;
        this.o = obj2;
        this.p = obj3;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.m;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        switch (b) {
            case 0:
                return new bk((SnapshotStateList) obj4, obj3, (pk) obj2, (byte) 0);
            case 1:
                i10 i10Var = (i10) obj2;
                ((dx4) obj4).a((ym3) obj3, i10Var);
                return new t5(i10Var, (byte) 4);
            case 2:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj4;
                ep4 ep4Var = (ep4) obj3;
                snapshotStateList.add(ep4Var);
                return new bk((sd1) obj2, ep4Var, snapshotStateList);
            case 3:
                aj5 aj5Var = (aj5) obj2;
                ((dx4) obj4).a((ym3) obj3, aj5Var);
                return new t5(aj5Var, (byte) 13);
            default:
                ea7 ea7Var = (ea7) obj4;
                da7 da7Var = (da7) obj3;
                cy0 cy0Var = null;
                if (tq1.c(ea7Var.a(), da7Var.b) < 0) {
                    long j = da7Var.b;
                    AtomicReference atomicReference = ea7Var.m;
                    while (true) {
                        Object obj5 = atomicReference.get();
                        Long l = (Long) obj5;
                        if (l == null) {
                            ed0.l("Start the timer with startTimer before calling addTime");
                            return null;
                        }
                        if (j <= 0) {
                            ed0.j("Cannot call addTime with a negative duration");
                            return null;
                        }
                        Long lValueOf = Long.valueOf(tq1.d(j) + l.longValue());
                        do {
                            if (atomicReference.compareAndSet(obj5, lValueOf)) {
                            }
                        } while (atomicReference.get() == obj5);
                    }
                }
                ua3.Y(ea7Var, null, null, new r83((s83) obj2, cy0Var, (byte) 1), 3);
                return Unit.a;
        }
    }
}
