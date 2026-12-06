package defpackage;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class lz6 implements Lazy, Serializable {
    public qf2 i;
    public volatile Object m = y06.H;
    public final Object n = this;

    public lz6(qf2 qf2Var) {
        this.i = qf2Var;
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object objB;
        Object obj = this.m;
        y06 y06Var = y06.H;
        if (obj != y06Var) {
            return obj;
        }
        synchronized (this.n) {
            objB = this.m;
            if (objB == y06Var) {
                qf2 qf2Var = this.i;
                qf2Var.getClass();
                objB = qf2Var.b();
                this.m = objB;
                this.i = null;
            }
        }
        return objB;
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this.m != y06.H;
    }

    public final String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
