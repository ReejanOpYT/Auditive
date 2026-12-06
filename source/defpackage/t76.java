package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t76 {
    public static final i76 a = new i76(new byte[0], 0, 0, null);
    public static final int b;
    public static final int c;
    public static final int d;
    public static final int e;
    public static final AtomicReferenceArray f;
    public static final AtomicReferenceArray g;

    static {
        int iIntValue;
        int i = 0;
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        int i2 = iHighestOneBit / 2;
        int i3 = i2 >= 1 ? i2 : 1;
        c = i3;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", ua3.m(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304");
        property.getClass();
        Integer numM = dw6.M(10, property);
        if (numM != null && (iIntValue = numM.intValue()) >= 0) {
            i = iIntValue;
        }
        d = i;
        int i4 = i / i3;
        if (i4 < 8192) {
            i4 = 8192;
        }
        e = i4;
        f = new AtomicReferenceArray(iHighestOneBit);
        g = new AtomicReferenceArray(i3);
    }

    public static final void a(i76 i76Var) {
        i76 i76Var2 = a;
        i76Var.getClass();
        if (i76Var.f != null || i76Var.g != null) {
            ed0.j("Failed requirement.");
            return;
        }
        bt5 bt5Var = i76Var.d;
        if (bt5Var != null && bt5Var.a != 0) {
            int iDecrementAndGet = bt5.b.decrementAndGet(bt5Var);
            if (iDecrementAndGet >= 0) {
                return;
            }
            if (iDecrementAndGet != -1) {
                cr4.b(iDecrementAndGet + 1, "Shared copies count is negative: ");
                return;
            }
            bt5Var.a = 0;
        }
        AtomicReferenceArray atomicReferenceArray = f;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        i76Var.b = 0;
        i76Var.e = true;
        while (true) {
            i76 i76Var3 = (i76) atomicReferenceArray.get(id);
            if (i76Var3 != i76Var2) {
                int i = i76Var3 != null ? i76Var3.c : 0;
                if (i < 65536) {
                    i76Var.f = i76Var3;
                    i76Var.c = i + SharedConstants.DefaultBufferSize;
                    while (!atomicReferenceArray.compareAndSet(id, i76Var3, i76Var)) {
                        if (atomicReferenceArray.get(id) != i76Var3) {
                        }
                    }
                    return;
                }
                if (d <= 0) {
                    return;
                }
                i76Var.b = 0;
                i76Var.e = true;
                int id2 = (int) ((((long) c) - 1) & Thread.currentThread().getId());
                AtomicReferenceArray atomicReferenceArray2 = g;
                int i2 = 0;
                while (true) {
                    i76 i76Var4 = (i76) atomicReferenceArray2.get(id2);
                    if (i76Var4 != i76Var2) {
                        int i3 = (i76Var4 != null ? i76Var4.c : 0) + SharedConstants.DefaultBufferSize;
                        if (i3 <= e) {
                            i76Var.f = i76Var4;
                            i76Var.c = i3;
                            while (!atomicReferenceArray2.compareAndSet(id2, i76Var4, i76Var)) {
                                if (atomicReferenceArray2.get(id2) != i76Var4) {
                                }
                            }
                            return;
                        }
                        int i4 = c;
                        if (i2 >= i4) {
                            return;
                        }
                        i2++;
                        id2 = (id2 + 1) & (i4 - 1);
                    }
                }
            }
        }
    }

    public static final i76 b() {
        AtomicReferenceArray atomicReferenceArray;
        i76 i76Var;
        i76 i76Var2;
        int id = (int) ((((long) b) - 1) & Thread.currentThread().getId());
        do {
            atomicReferenceArray = f;
            i76Var = a;
            i76Var2 = (i76) atomicReferenceArray.getAndSet(id, i76Var);
        } while (ua3.m(i76Var2, i76Var));
        if (i76Var2 != null) {
            atomicReferenceArray.set(id, i76Var2.f);
            i76Var2.f = null;
            i76Var2.c = 0;
            return i76Var2;
        }
        atomicReferenceArray.set(id, null);
        if (d <= 0) {
            return new i76();
        }
        int i = c;
        int id2 = (int) (Thread.currentThread().getId() & (((long) i) - 1));
        int i2 = 0;
        while (true) {
            AtomicReferenceArray atomicReferenceArray2 = g;
            i76 i76Var3 = (i76) atomicReferenceArray2.getAndSet(id2, i76Var);
            if (!ua3.m(i76Var3, i76Var)) {
                if (i76Var3 != null) {
                    atomicReferenceArray2.set(id2, i76Var3.f);
                    i76Var3.f = null;
                    i76Var3.c = 0;
                    return i76Var3;
                }
                atomicReferenceArray2.set(id2, null);
                if (i2 >= i) {
                    return new i76();
                }
                id2 = (id2 + 1) & (i - 1);
                i2++;
            }
        }
    }
}
