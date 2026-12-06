package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ld0 {
    public final yc0 a;
    public final dm6 b;
    public final y31 c;
    public final String d;
    public final byte[] e = new byte[131072];
    public long f;
    public long g;
    public volatile boolean h;

    public ld0(yc0 yc0Var, y31 y31Var) {
        this.a = yc0Var;
        this.b = yc0Var.i;
        this.c = y31Var;
        String str = y31Var.h;
        this.d = str == null ? y31Var.a.toString() : str;
        this.f = y31Var.f;
    }

    public final void a() throws IOException {
        long j;
        long jF;
        if (this.h) {
            throw new InterruptedIOException();
        }
        dm6 dm6Var = this.b;
        String str = this.d;
        y31 y31Var = this.c;
        long j2 = y31Var.f;
        long j3 = y31Var.g;
        synchronized (dm6Var) {
            j = Long.MAX_VALUE;
            long j4 = j3 == -1 ? Long.MAX_VALUE : j3 + j2;
            long j5 = j4 < 0 ? Long.MAX_VALUE : j4;
            while (j2 < j5) {
                long jE = dm6Var.e(j2, j5 - j2, str);
                if (jE <= 0) {
                    jE = -jE;
                }
                j2 += jE;
            }
        }
        y31 y31Var2 = this.c;
        long j6 = y31Var2.g;
        if (j6 != -1) {
            this.g = y31Var2.f + j6;
        } else {
            long jA = dx0.a(this.b.f(this.d));
            if (jA == -1) {
                jA = -1;
            }
            this.g = jA;
        }
        while (true) {
            long j7 = this.g;
            if (j7 != -1 && this.f >= j7) {
                return;
            }
            if (this.h) {
                throw new InterruptedIOException();
            }
            long j8 = this.g;
            long jE2 = this.b.e(this.f, j8 == -1 ? j : j8 - this.f, this.d);
            if (jE2 > 0) {
                this.f += jE2;
            } else {
                long j9 = -jE2;
                if (j9 == j) {
                    j9 = -1;
                }
                long j10 = this.f;
                y31 y31Var3 = this.c;
                yc0 yc0Var = this.a;
                boolean z = true;
                boolean z2 = j10 + j9 == this.g || j9 == -1;
                if (j9 != -1) {
                    x31 x31VarA = y31Var3.a();
                    x31VarA.f = j10;
                    x31VarA.g = j9;
                    try {
                        jF = yc0Var.f(x31VarA.a());
                    } catch (IOException unused) {
                        m35.l(yc0Var);
                        jF = -1;
                        z = false;
                    }
                } else {
                    jF = -1;
                    z = false;
                }
                if (!z) {
                    if (this.h) {
                        throw new InterruptedIOException();
                    }
                    x31 x31VarA2 = y31Var3.a();
                    x31VarA2.f = j10;
                    x31VarA2.g = -1L;
                    try {
                        jF = yc0Var.f(x31VarA2.a());
                    } catch (IOException e) {
                        m35.l(yc0Var);
                        throw e;
                    }
                }
                if (z2 && jF != -1) {
                    long j11 = jF + j10;
                    try {
                        if (this.g != j11) {
                            this.g = j11;
                        }
                    } catch (IOException e2) {
                        m35.l(yc0Var);
                        throw e2;
                    }
                }
                int i = 0;
                int i2 = 0;
                while (i != -1) {
                    if (this.h) {
                        throw new InterruptedIOException();
                    }
                    byte[] bArr = this.e;
                    i = yc0Var.read(bArr, 0, bArr.length);
                    if (i != -1) {
                        i2 += i;
                    }
                }
                if (z2) {
                    long j12 = ((long) i2) + j10;
                    if (this.g != j12) {
                        this.g = j12;
                    }
                }
                yc0Var.close();
                this.f = j10 + ((long) i2);
            }
            j = Long.MAX_VALUE;
        }
    }
}
