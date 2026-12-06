package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dw2 implements Closeable {
    public static final Logger q = Logger.getLogger(nv2.class.getName());
    public final f90 i;
    public final t80 m;
    public int n;
    public boolean o;
    public final ev2 p;

    public dw2(tp5 tp5Var) {
        tp5Var.getClass();
        this.i = tp5Var;
        t80 t80Var = new t80();
        this.m = t80Var;
        this.n = 16384;
        this.p = new ev2(t80Var);
    }

    public final synchronized void c(lc6 lc6Var) {
        try {
            lc6Var.getClass();
            if (this.o) {
                throw new IOException("closed");
            }
            int i = this.n;
            int i2 = lc6Var.a;
            if ((i2 & 32) != 0) {
                i = lc6Var.b[5];
            }
            this.n = i;
            if (((i2 & 2) != 0 ? lc6Var.b[1] : -1) != -1) {
                ev2 ev2Var = this.p;
                int iMin = Math.min((i2 & 2) != 0 ? lc6Var.b[1] : -1, 16384);
                int i3 = ev2Var.d;
                if (i3 != iMin) {
                    if (iMin < i3) {
                        ev2Var.b = Math.min(ev2Var.b, iMin);
                    }
                    ev2Var.c = true;
                    ev2Var.d = iMin;
                    int i4 = ev2Var.h;
                    if (iMin < i4) {
                        if (iMin == 0) {
                            op2[] op2VarArr = ev2Var.e;
                            qr.T(0, op2VarArr.length, null, op2VarArr);
                            ev2Var.f = ev2Var.e.length - 1;
                            ev2Var.g = 0;
                            ev2Var.h = 0;
                        } else {
                            ev2Var.a(i4 - iMin);
                        }
                    }
                }
            }
            h(0, 0, 4, 1);
            this.i.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.o = true;
        this.i.close();
    }

    public final synchronized void e(boolean z, int i, t80 t80Var, int i2) {
        if (this.o) {
            throw new IOException("closed");
        }
        h(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            f90 f90Var = this.i;
            t80Var.getClass();
            f90Var.K(t80Var, i2);
        }
    }

    public final synchronized void flush() {
        if (this.o) {
            throw new IOException("closed");
        }
        this.i.flush();
    }

    public final void h(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = q;
        if (logger.isLoggable(level)) {
            logger.fine(nv2.a(false, i, i2, i3, i4));
        }
        if (i2 > this.n) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.n + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            ed0.d(gn4.l(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = ml7.a;
        f90 f90Var = this.i;
        f90Var.writeByte((i2 >>> 16) & 255);
        f90Var.writeByte((i2 >>> 8) & 255);
        f90Var.writeByte(i2 & 255);
        f90Var.writeByte(i3 & 255);
        f90Var.writeByte(i4 & 255);
        f90Var.writeInt(i & ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
    }

    public final synchronized void j(int i, byte[] bArr, int i2) {
        try {
            if (i2 == 0) {
                throw null;
            }
            if (this.o) {
                throw new IOException("closed");
            }
            if (g21.a(i2) == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            h(0, bArr.length + 8, 7, 0);
            this.i.writeInt(i);
            this.i.writeInt(g21.a(i2));
            if (bArr.length != 0) {
                this.i.write(bArr);
            }
            this.i.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void n(int i, ArrayList arrayList, boolean z) {
        if (this.o) {
            throw new IOException("closed");
        }
        this.p.d(arrayList);
        long j = this.m.m;
        long jMin = Math.min(this.n, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        h(i, (int) jMin, 1, i2);
        this.i.K(this.m, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.n, j2);
                j2 -= jMin2;
                h(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.i.K(this.m, jMin2);
            }
        }
    }

    public final synchronized void r(int i, int i2, boolean z) {
        if (this.o) {
            throw new IOException("closed");
        }
        h(0, 8, 6, z ? 1 : 0);
        this.i.writeInt(i);
        this.i.writeInt(i2);
        this.i.flush();
    }

    public final synchronized void w(int i, int i2) {
        try {
            if (i2 == 0) {
                throw null;
            }
            if (this.o) {
                throw new IOException("closed");
            }
            if (g21.a(i2) == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            h(i, 4, 3, 0);
            this.i.writeInt(g21.a(i2));
            this.i.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void x(int i, long j) {
        if (this.o) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        h(i, 4, 8, 0);
        this.i.writeInt((int) j);
        this.i.flush();
    }
}
