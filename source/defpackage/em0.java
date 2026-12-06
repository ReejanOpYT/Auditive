package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class em0 implements Closeable {
    public final pw i;
    public final Object m;
    public final sf2 n;
    public qf2 o;

    public em0(pw pwVar, Object obj, sf2 sf2Var) {
        pwVar.getClass();
        obj.getClass();
        this.i = pwVar;
        this.m = obj;
        this.n = sf2Var;
        this.o = new w10((byte) 10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.o.b();
    }
}
