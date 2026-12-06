package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vw5 implements Closeable {
    public final byte[] c() throws IOException {
        long jE = e();
        if (jE > 2147483647L) {
            gc2.k(g21.l(jE, "Cannot buffer entire body for content length: "));
            return null;
        }
        g90 g90VarJ = j();
        try {
            byte[] bArrQ = g90VarJ.q();
            g90VarJ.close();
            int length = bArrQ.length;
            if (jE == -1 || jE == length) {
                return bArrQ;
            }
            throw new IOException("Content-Length (" + jE + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m35.k(g90VarJ, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ml7.d(j());
    }

    public abstract long e();

    public abstract j94 h();

    public g90 j() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }

    public final String n() throws IOException {
        Charset charsetA;
        g90 g90VarJ = j();
        try {
            j94 j94VarH = h();
            if (j94VarH == null || (charsetA = j94VarH.a(cj0.a)) == null) {
                charsetA = cj0.a;
            }
            String strL = g90VarJ.L(ml7.r(g90VarJ, charsetA));
            g90VarJ.close();
            return strL;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m35.k(g90VarJ, th);
                throw th2;
            }
        }
    }
}
