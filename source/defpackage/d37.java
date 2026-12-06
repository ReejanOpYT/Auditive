package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class d37 implements u31 {
    public final u31 i;
    public final wc0 m;
    public boolean n;
    public long o;

    public d37(u31 u31Var, wc0 wc0Var) {
        u31Var.getClass();
        this.i = u31Var;
        wc0Var.getClass();
        this.m = wc0Var;
    }

    @Override // defpackage.u31
    public final void close() throws vc0 {
        wc0 wc0Var = this.m;
        try {
            this.i.close();
            if (this.n) {
                this.n = false;
                if (wc0Var.c == null) {
                    return;
                }
                try {
                    wc0Var.a();
                } catch (IOException e) {
                    throw new vc0(e);
                }
            }
        } catch (Throwable th) {
            if (this.n) {
                this.n = false;
                if (wc0Var.c != null) {
                    try {
                        wc0Var.a();
                    } catch (IOException e2) {
                        throw new vc0(e2);
                    }
                }
            }
            throw th;
        }
    }

    @Override // defpackage.u31
    public final long f(y31 y31Var) throws vc0 {
        long jF = this.i.f(y31Var);
        this.o = jF;
        if (jF == 0) {
            return 0L;
        }
        if (y31Var.g == -1 && jF != -1) {
            y31Var = y31Var.c(0L, jF);
        }
        int i = y31Var.i;
        this.n = true;
        wc0 wc0Var = this.m;
        wc0Var.getClass();
        y31Var.h.getClass();
        if (y31Var.g == -1 && (i & 2) == 2) {
            wc0Var.c = null;
        } else {
            wc0Var.c = y31Var;
            wc0Var.d = (i & 4) == 4 ? wc0Var.b : Long.MAX_VALUE;
            wc0Var.h = 0L;
            try {
                wc0Var.b(y31Var);
            } catch (IOException e) {
                throw new vc0(e);
            }
        }
        return this.o;
    }

    @Override // defpackage.u31
    public final Map n() {
        return this.i.n();
    }

    @Override // defpackage.q31
    public final int read(byte[] bArr, int i, int i2) throws vc0 {
        if (this.o == 0) {
            return -1;
        }
        int i3 = this.i.read(bArr, i, i2);
        if (i3 > 0) {
            wc0 wc0Var = this.m;
            y31 y31Var = wc0Var.c;
            if (y31Var != null) {
                int i4 = 0;
                while (i4 < i3) {
                    try {
                        if (wc0Var.g == wc0Var.d) {
                            wc0Var.a();
                            wc0Var.b(y31Var);
                        }
                        int iMin = (int) Math.min(i3 - i4, wc0Var.d - wc0Var.g);
                        OutputStream outputStream = wc0Var.f;
                        int i5 = nl7.a;
                        outputStream.write(bArr, i + i4, iMin);
                        i4 += iMin;
                        long j = iMin;
                        wc0Var.g += j;
                        wc0Var.h += j;
                    } catch (IOException e) {
                        throw new vc0(e);
                    }
                }
            }
            long j2 = this.o;
            if (j2 != -1) {
                this.o = j2 - ((long) i3);
            }
        }
        return i3;
    }

    @Override // defpackage.u31
    public final Uri u() {
        return this.i.u();
    }

    @Override // defpackage.u31
    public final void w(n61 n61Var) {
        n61Var.getClass();
        this.i.w(n61Var);
    }
}
