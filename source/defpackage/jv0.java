package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jv0 implements uz5, an4 {
    public final uz5 i;
    public final an4 m;
    public lz0 n;
    public Throwable o;

    public jv0(uz5 uz5Var) {
        cn4 cn4Var = new cn4();
        uz5Var.getClass();
        this.i = uz5Var;
        this.m = cn4Var;
    }

    @Override // defpackage.uz5
    public final b06 b0(String str) {
        str.getClass();
        return this.i.b0(str);
    }

    @Override // defpackage.an4
    public final Object c(cy0 cy0Var) {
        return this.m.c(cy0Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        this.i.close();
    }

    @Override // defpackage.an4
    public final void e(Object obj) {
        this.m.e(null);
    }

    public final void h(StringBuilder sb) {
        if (this.n == null && this.o == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
            return;
        }
        sb.append("\t\tStatus: Acquired connection");
        sb.append('\n');
        lz0 lz0Var = this.n;
        if (lz0Var != null) {
            sb.append("\t\tCoroutine: " + lz0Var);
            sb.append('\n');
        }
        Throwable th = this.o;
        if (th != null) {
            sb.append("\t\tAcquired:");
            sb.append('\n');
            Iterator it = on0.f0(wv6.j0(bc1.J(th)), 1).iterator();
            while (it.hasNext()) {
                sb.append("\t\t" + ((String) it.next()));
                sb.append('\n');
            }
        }
    }

    public final String toString() {
        return this.i.toString();
    }

    @Override // defpackage.an4
    public final boolean tryLock() {
        return this.m.tryLock();
    }
}
