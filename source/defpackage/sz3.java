package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sz3 extends ta3 {
    public final m5 a0;
    public final MutableState b0;

    public sz3(m5 m5Var, MutableState mutableState) {
        this.a0 = m5Var;
        this.b0 = mutableState;
    }

    public final void N(Object obj) throws Exception {
        Unit unit;
        r5 r5Var = this.a0.a;
        if (r5Var != null) {
            r5Var.N(obj);
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit != null) {
            return;
        }
        ed0.l("Launcher has not been initialized");
    }
}
