package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tw5 implements Closeable {
    public final mx2 i;
    public final qi0 m;
    public final CharSequence n;
    public final int o;
    public final CharSequence p;

    public tw5(CharSequence charSequence, int i, CharSequence charSequence2, mx2 mx2Var, qi0 qi0Var) {
        charSequence.getClass();
        charSequence2.getClass();
        qi0Var.getClass();
        this.i = mx2Var;
        this.m = qi0Var;
        this.n = charSequence;
        this.o = i;
        this.p = charSequence2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.m.e();
        this.i.e();
    }
}
