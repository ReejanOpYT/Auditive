package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q52 extends v13 {
    public final l45 i;
    public final u52 m;
    public final String n;
    public final Closeable o;
    public boolean p;
    public up5 q;

    public q52(l45 l45Var, u52 u52Var, String str, Closeable closeable) {
        this.i = l45Var;
        this.m = u52Var;
        this.n = str;
        this.o = closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.p = true;
            up5 up5Var = this.q;
            if (up5Var != null) {
                g.a(up5Var);
            }
            Closeable closeable = this.o;
            if (closeable != null) {
                g.a(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.v13
    public final synchronized g90 e() {
        if (this.p) {
            throw new IllegalStateException("closed");
        }
        up5 up5Var = this.q;
        if (up5Var != null) {
            return up5Var;
        }
        sr6 sr6VarN = this.m.n(this.i);
        sr6VarN.getClass();
        up5 up5Var2 = new up5(sr6VarN);
        this.q = up5Var2;
        return up5Var2;
    }
}
