package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public interface ev4 extends AutoCloseable {
    void U(Object obj);

    void a();

    @Override // java.lang.AutoCloseable
    default void close() {
        a();
    }

    Object o();
}
