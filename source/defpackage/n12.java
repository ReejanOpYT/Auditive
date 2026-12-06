package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n12 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ kw7 m;
    public final /* synthetic */ MutableState n;

    public /* synthetic */ n12(kw7 kw7Var, MutableState mutableState, byte b) {
        this.i = b;
        this.m = kw7Var;
        this.n = mutableState;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        kw7 kw7Var = this.m;
        MutableState mutableState = this.n;
        switch (b) {
            case 0:
                mutableState.setValue(kw7Var);
                break;
            case 1:
                mutableState.setValue(kw7Var);
                break;
            default:
                mutableState.setValue(kw7Var);
                break;
        }
        return unit;
    }
}
