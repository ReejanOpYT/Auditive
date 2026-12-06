package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x33 implements Lazy, Serializable {
    public final hw4 i;

    public x33(hw4 hw4Var) {
        this.i = hw4Var;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        return this.i;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return true;
    }

    public final String toString() {
        return String.valueOf(this.i);
    }
}
