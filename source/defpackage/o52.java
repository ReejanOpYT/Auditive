package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class o52 implements bn6 {
    public final le3 i;
    public long m;
    public boolean n;

    public o52(le3 le3Var) {
        le3Var.getClass();
        this.i = le3Var;
        this.m = 0L;
    }

    @Override // defpackage.bn6
    public final void K(t80 t80Var, long j) {
        t80Var.getClass();
        if (this.n) {
            ed0.l("closed");
            return;
        }
        le3 le3Var = this.i;
        long j2 = this.m;
        le3Var.getClass();
        u14.g(t80Var.m, 0L, j);
        long j3 = j2 + j;
        while (j2 < j3) {
            j76 j76Var = t80Var.i;
            j76Var.getClass();
            int iMin = (int) Math.min(j3 - j2, j76Var.c - j76Var.b);
            byte[] bArr = j76Var.a;
            int i = j76Var.b;
            synchronized (le3Var) {
                bArr.getClass();
                le3Var.p.seek(j2);
                le3Var.p.write(bArr, i, iMin);
            }
            int i2 = j76Var.b + iMin;
            j76Var.b = i2;
            long j4 = iMin;
            j2 += j4;
            t80Var.m -= j4;
            if (i2 == j76Var.c) {
                t80Var.i = j76Var.a();
                s76.a(j76Var);
            }
        }
        this.m += j;
    }

    @Override // defpackage.bn6, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        le3 le3Var = this.i;
        if (this.n) {
            return;
        }
        this.n = true;
        ReentrantLock reentrantLock = le3Var.o;
        reentrantLock.lock();
        try {
            int i = le3Var.n - 1;
            le3Var.n = i;
            if (i == 0 && le3Var.m) {
                reentrantLock.unlock();
                synchronized (le3Var) {
                    le3Var.p.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // defpackage.bn6, java.io.Flushable
    public final void flush() {
        if (this.n) {
            ed0.l("closed");
            return;
        }
        le3 le3Var = this.i;
        synchronized (le3Var) {
            le3Var.p.getFD().sync();
        }
    }

    @Override // defpackage.bn6
    public final x97 timeout() {
        return x97.d;
    }
}
