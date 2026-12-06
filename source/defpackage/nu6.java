package defpackage;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nu6 implements mu6 {
    public final ow i = new ow(0);

    public final boolean h(int i) {
        return (this.i.get() & i) != 0;
    }

    public final void j(int i) {
        ow owVar;
        int i2;
        do {
            owVar = this.i;
            i2 = owVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!owVar.compareAndSet(i2, i2 | i));
    }
}
