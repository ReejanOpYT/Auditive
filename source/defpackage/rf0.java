package defpackage;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import org.jsoup.internal.SharedConstants;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rf0 implements yx {
    public final File a;
    public int b;
    public int c;
    public int d;
    public long e;
    public BufferedOutputStream f;
    public int g;
    public boolean h;
    public p85 i;

    public rf0(File file) {
        this.a = file;
        p85 p85Var = p85.o;
        p85Var.getClass();
        this.i = p85Var;
        tw twVar = tw.r;
    }

    public static boolean C(pc2 pc2Var) {
        int i = pc2Var.L;
        return (i == 2 || i == 4) && pc2Var.K > 0 && pc2Var.J > 0;
    }

    @Override // defpackage.yx
    public final void A(boolean z) {
    }

    @Override // defpackage.yx
    public final void b(p85 p85Var) {
        p85Var.getClass();
        this.i = p85Var;
    }

    @Override // defpackage.yx
    public final p85 c() {
        return this.i;
    }

    @Override // defpackage.yx
    public final boolean d() {
        return this.h;
    }

    @Override // defpackage.yx
    public final void e() {
        this.h = true;
    }

    @Override // defpackage.yx
    public final boolean f() {
        return false;
    }

    @Override // defpackage.yx
    public final void flush() {
        this.h = false;
    }

    @Override // defpackage.yx
    public final void g(int i) {
    }

    @Override // defpackage.yx
    public final boolean i(pc2 pc2Var) {
        pc2Var.getClass();
        return C(pc2Var);
    }

    @Override // defpackage.yx
    public final int j(pc2 pc2Var) {
        return C(pc2Var) ? 2 : 0;
    }

    @Override // defpackage.yx
    public final void m() {
    }

    @Override // defpackage.yx
    public final long n(boolean z) {
        int i = this.b;
        if (i <= 0) {
            return 0L;
        }
        return (this.e * 1000000) / ((long) i);
    }

    @Override // defpackage.yx
    public final void o() {
    }

    @Override // defpackage.yx
    public final void p(pc2 pc2Var, int[] iArr) throws tx {
        pc2Var.getClass();
        if (!C(pc2Var)) {
            throw new tx("Capturing sink needs PCM16/FLOAT", pc2Var);
        }
        this.b = pc2Var.K;
        int i = pc2Var.J;
        this.c = i;
        int i2 = pc2Var.L;
        this.d = i2;
        this.g = i * (i2 != 4 ? 2 : 4);
        this.e = 0L;
        this.h = false;
        BufferedOutputStream bufferedOutputStream = this.f;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (Throwable unused) {
            }
        }
        this.f = new BufferedOutputStream(new FileOutputStream(this.a), SharedConstants.DefaultBufferSize);
    }

    @Override // defpackage.yx
    public final void q(tw twVar) {
        twVar.getClass();
    }

    @Override // defpackage.yx
    public final void r(vx vxVar) {
    }

    @Override // defpackage.yx
    public final void reset() {
        try {
            BufferedOutputStream bufferedOutputStream = this.f;
            if (bufferedOutputStream != null) {
                bufferedOutputStream.close();
            }
        } catch (Throwable unused) {
        }
        this.f = null;
    }

    @Override // defpackage.yx
    public final void s() {
    }

    @Override // defpackage.yx
    public final void t(float f) {
    }

    @Override // defpackage.yx
    public final void v() {
    }

    @Override // defpackage.yx
    public final void w(r00 r00Var) {
        r00Var.getClass();
    }

    @Override // defpackage.yx
    public final void x() {
    }

    @Override // defpackage.yx
    public final boolean y(ByteBuffer byteBuffer, long j, int i) throws IOException {
        byte[] bArr;
        byteBuffer.getClass();
        BufferedOutputStream bufferedOutputStream = this.f;
        if (bufferedOutputStream != null) {
            if (this.d == 4) {
                FloatBuffer floatBufferAsFloatBuffer = byteBuffer.order(ByteOrder.LITTLE_ENDIAN).asFloatBuffer();
                bArr = new byte[floatBufferAsFloatBuffer.remaining() * 2];
                int i2 = 0;
                while (floatBufferAsFloatBuffer.hasRemaining()) {
                    int iM = zc1.m((int) (floatBufferAsFloatBuffer.get() * 32767.0f), -32768, 32767);
                    int i3 = i2 + 1;
                    bArr[i2] = (byte) (iM & 255);
                    i2 += 2;
                    bArr[i3] = (byte) ((iM >> 8) & 255);
                }
            } else {
                bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
            }
            if (bArr.length != 0) {
                bufferedOutputStream.write(bArr);
                long j2 = this.e;
                int length = bArr.length;
                int i4 = this.g;
                if (i4 < 1) {
                    i4 = 1;
                }
                this.e = j2 + ((long) (length / i4));
                return false;
            }
        }
        return false;
    }
}
