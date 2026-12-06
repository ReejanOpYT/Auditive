package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class p52 implements sr6 {
    public final le3 i;
    public long m;
    public boolean n;

    public p52(le3 le3Var, long j) {
        this.i = le3Var;
        this.m = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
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

    @Override // defpackage.sr6
    public final long i(t80 t80Var, long j) {
        long j2;
        long j3;
        int i;
        t80Var.getClass();
        if (this.n) {
            ed0.l("closed");
            return 0L;
        }
        le3 le3Var = this.i;
        long j4 = this.m;
        if (j < 0) {
            ed0.d(g21.l(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                j76 j76VarR = t80Var.R(1);
                byte[] bArr = j76VarR.a;
                int i2 = j76VarR.c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (le3Var) {
                    bArr.getClass();
                    le3Var.p.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = le3Var.p.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (j76VarR.b == j76VarR.c) {
                        t80Var.i = j76VarR.a();
                        s76.a(j76VarR);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    j76VarR.c += i;
                    long j7 = i;
                    j6 += j7;
                    t80Var.m += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.m += j3;
        }
        return j3;
    }

    @Override // defpackage.sr6
    public final x97 timeout() {
        return x97.d;
    }
}
