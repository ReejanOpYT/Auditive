package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rv implements sr6 {
    public final /* synthetic */ byte i = 1;
    public final Object m;
    public final Object n;

    public rv(InputStream inputStream, x97 x97Var) {
        inputStream.getClass();
        this.m = inputStream;
        this.n = x97Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                sq6 sq6Var = (sq6) obj;
                rv rvVar = (rv) this.n;
                sq6Var.h();
                try {
                    try {
                        rvVar.close();
                        if (sq6Var.i()) {
                            throw sq6Var.k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!sq6Var.i()) {
                            throw e;
                        }
                        throw sq6Var.k(e);
                    }
                } catch (Throwable th) {
                    sq6Var.i();
                    throw th;
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.sr6
    public final long i(t80 t80Var, long j) throws IOException {
        byte b = this.i;
        Object obj = this.m;
        Object obj2 = this.n;
        t80Var.getClass();
        switch (b) {
            case 0:
                sq6 sq6Var = (sq6) obj;
                rv rvVar = (rv) obj2;
                sq6Var.h();
                try {
                    try {
                        long jI = rvVar.i(t80Var, j);
                        if (sq6Var.i()) {
                            throw sq6Var.k(null);
                        }
                        return jI;
                    } catch (IOException e) {
                        if (sq6Var.i()) {
                            throw sq6Var.k(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    sq6Var.i();
                    throw th;
                }
            default:
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    ed0.d(g21.l(j, "byteCount < 0: "));
                    return 0L;
                }
                try {
                    ((x97) obj2).f();
                    j76 j76VarR = t80Var.R(1);
                    int i = ((InputStream) obj).read(j76VarR.a, j76VarR.c, (int) Math.min(j, 8192 - j76VarR.c));
                    if (i == -1) {
                        if (j76VarR.b == j76VarR.c) {
                            t80Var.i = j76VarR.a();
                            s76.a(j76VarR);
                        }
                        return -1L;
                    }
                    j76VarR.c += i;
                    long j2 = i;
                    t80Var.m += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (e2.getCause() != null) {
                        String message = e2.getMessage();
                        if (message != null ? wv6.P(message, "getsockname failed", false) : false) {
                            throw new IOException(e2);
                        }
                    }
                    throw e2;
                }
        }
    }

    @Override // defpackage.sr6
    public final x97 timeout() {
        switch (this.i) {
            case 0:
                return (sq6) this.m;
            default:
                return (x97) this.n;
        }
    }

    public final String toString() {
        switch (this.i) {
            case 0:
                return "AsyncTimeout.source(" + ((rv) this.n) + ')';
            default:
                return "source(" + ((InputStream) this.m) + ')';
        }
    }

    public rv(sq6 sq6Var, rv rvVar) {
        this.m = sq6Var;
        this.n = rvVar;
    }
}
