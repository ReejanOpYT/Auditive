package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tp5 implements f90 {
    public final bn6 i;
    public final t80 m;
    public boolean n;

    public tp5(bn6 bn6Var) {
        bn6Var.getClass();
        this.i = bn6Var;
        this.m = new t80();
    }

    @Override // defpackage.f90
    public final f90 H(int i, byte[] bArr) {
        bArr.getClass();
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.write(bArr, 0, i);
        c();
        return this;
    }

    @Override // defpackage.f90
    public final f90 I(String str) {
        str.getClass();
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.h0(str);
        c();
        return this;
    }

    @Override // defpackage.bn6
    public final void K(t80 t80Var, long j) {
        t80Var.getClass();
        if (this.n) {
            ed0.l("closed");
        } else {
            this.m.K(t80Var, j);
            c();
        }
    }

    @Override // defpackage.f90
    public final f90 N(long j) {
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.d0(j);
        c();
        return this;
    }

    @Override // defpackage.f90
    public final f90 Z(long j) {
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.W(j);
        c();
        return this;
    }

    @Override // defpackage.f90
    public final t80 b() {
        return this.m;
    }

    public final f90 c() {
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        t80 t80Var = this.m;
        long jE = t80Var.e();
        if (jE > 0) {
            this.i.K(t80Var, jE);
        }
        return this;
    }

    @Override // defpackage.f90
    public final f90 c0(zb0 zb0Var) {
        zb0Var.getClass();
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.S(zb0Var);
        c();
        return this;
    }

    @Override // defpackage.bn6, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        bn6 bn6Var = this.i;
        if (this.n) {
            return;
        }
        t80 t80Var = this.m;
        long j = t80Var.m;
        if (j > 0) {
            bn6Var.K(t80Var, j);
        }
        th = null;
        try {
            bn6Var.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.n = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.f90, defpackage.bn6, java.io.Flushable
    public final void flush() {
        if (this.n) {
            ed0.l("closed");
            return;
        }
        t80 t80Var = this.m;
        long j = t80Var.m;
        bn6 bn6Var = this.i;
        if (j > 0) {
            bn6Var.K(t80Var, j);
        }
        bn6Var.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.n;
    }

    @Override // defpackage.bn6
    public final x97 timeout() {
        return this.i.timeout();
    }

    public final String toString() {
        return "buffer(" + this.i + ')';
    }

    @Override // defpackage.f90
    public final f90 write(byte[] bArr) {
        bArr.getClass();
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.write(bArr, 0, bArr.length);
        c();
        return this;
    }

    @Override // defpackage.f90
    public final f90 writeByte(int i) {
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.V(i);
        c();
        return this;
    }

    @Override // defpackage.f90
    public final f90 writeInt(int i) {
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.e0(i);
        c();
        return this;
    }

    @Override // defpackage.f90
    public final f90 writeShort(int i) {
        if (this.n) {
            ed0.l("closed");
            return null;
        }
        this.m.f0(i);
        c();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.n) {
            int iWrite = this.m.write(byteBuffer);
            c();
            return iWrite;
        }
        ed0.l("closed");
        return 0;
    }
}
