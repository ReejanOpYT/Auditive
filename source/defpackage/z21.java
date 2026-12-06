package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class z21 implements Closeable {
    public tm5 i;
    public p73 m;
    public tm5 n;
    public tm5 o;
    public tm5 p;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((a06) this.o.get()).close();
    }
}
