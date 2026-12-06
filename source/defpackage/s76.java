package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s76 {
    public static final j76 a = new j76(new byte[0], 0, 0, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(j76 j76Var) {
        j76Var.getClass();
        if (j76Var.f != null || j76Var.g != null) {
            ed0.j("Failed requirement.");
            return;
        }
        if (j76Var.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        j76 j76Var2 = a;
        j76 j76Var3 = (j76) atomicReference.getAndSet(j76Var2);
        if (j76Var3 == j76Var2) {
            return;
        }
        int i = j76Var3 != null ? j76Var3.c : 0;
        if (i >= 65536) {
            atomicReference.set(j76Var3);
            return;
        }
        j76Var.f = j76Var3;
        j76Var.b = 0;
        j76Var.c = i + SharedConstants.DefaultBufferSize;
        atomicReference.set(j76Var);
    }

    public static final j76 b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (((long) b) - 1))];
        j76 j76Var = a;
        j76 j76Var2 = (j76) atomicReference.getAndSet(j76Var);
        if (j76Var2 == j76Var) {
            return new j76();
        }
        if (j76Var2 == null) {
            atomicReference.set(null);
            return new j76();
        }
        atomicReference.set(j76Var2.f);
        j76Var2.f = null;
        j76Var2.c = 0;
        return j76Var2;
    }
}
