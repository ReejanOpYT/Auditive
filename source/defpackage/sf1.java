package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class sf1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ nk2 m;
    public final /* synthetic */ MutableState n;

    public /* synthetic */ sf1(nk2 nk2Var, MutableState mutableState, byte b) {
        this.i = b;
        this.m = nk2Var;
        this.n = mutableState;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        nk2 nk2Var = this.m;
        MutableState mutableState = this.n;
        switch (b) {
            case 0:
                mutableState.setValue(nk2Var);
                break;
            default:
                mutableState.setValue(nk2Var);
                break;
        }
        return unit;
    }
}
