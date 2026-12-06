package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h91 implements ev4 {
    public static final /* synthetic */ long p = ur.a.objectFieldOffset(h91.class.getDeclaredField("top"));
    public final int i;
    public final int m;
    public final AtomicReferenceArray n;
    public final int[] o;
    private volatile /* synthetic */ long top;

    public h91(int i) {
        if (i <= 0) {
            ed0.d(gn4.l(i, "capacity should be positive but it is "));
            throw null;
        }
        if (i > 536870911) {
            ed0.d(gn4.l(i, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i * 4) - 1) * 2;
        this.i = iHighestOneBit;
        this.m = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i2 = iHighestOneBit + 1;
        this.n = new AtomicReferenceArray(i2);
        this.o = new int[i2];
    }

    @Override // defpackage.ev4
    public final void U(Object obj) {
        h91 h91Var;
        obj.getClass();
        j(obj);
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.m) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray atomicReferenceArray = this.n;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    h91Var = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = h91Var;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        ed0.j("index should be positive");
                        return;
                    }
                    while (true) {
                        long j = this.top;
                        long j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.o[iIdentityHashCode] = (int) (4294967295L & j);
                        h91 h91Var2 = this;
                        if (ur.a.compareAndSwapLong(h91Var2, p, j, j2)) {
                            return;
                        } else {
                            this = h91Var2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = h91Var.i;
            }
            i++;
            this = h91Var;
        }
    }

    @Override // defpackage.ev4
    public final void a() {
        while (h() != null) {
        }
    }

    public Object c(Object obj) {
        return obj;
    }

    public Object e() {
        return new byte[4096];
    }

    public final Object h() {
        int i;
        h91 h91Var;
        while (true) {
            long j = this.top;
            if (j != 0) {
                long j2 = ((j >> 32) & 4294967295L) + 1;
                i = (int) (4294967295L & j);
                if (i != 0) {
                    h91Var = this;
                    if (ur.a.compareAndSwapLong(h91Var, p, j, (j2 << 32) | ((long) this.o[i]))) {
                        break;
                    }
                    this = h91Var;
                }
            }
            i = 0;
            h91Var = this;
            break;
        }
        if (i == 0) {
            return null;
        }
        return h91Var.n.getAndSet(i, null);
    }

    public void j(Object obj) {
        obj.getClass();
    }

    @Override // defpackage.ev4
    public final Object o() {
        Object objH = h();
        return objH != null ? c(objH) : e();
    }
}
