package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ig3 implements rg2, Serializable {
    public final byte i;

    /* JADX WARN: Multi-variable type inference failed */
    public ig3(int i) {
        this.i = i;
    }

    @Override // defpackage.rg2
    public final int getArity() {
        return this.i;
    }

    public final String toString() {
        dt5.a.getClass();
        return et5.a(this);
    }
}
