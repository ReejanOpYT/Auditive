package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ho1 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ MutableState m;
    public final /* synthetic */ ml4 n;

    public /* synthetic */ ho1(MutableState mutableState, ml4 ml4Var, byte b) {
        this.i = b;
        this.m = mutableState;
        this.n = ml4Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        ml4 ml4Var = this.n;
        MutableState mutableState = this.m;
        switch (b) {
            case 0:
                mutableState.setValue(Boolean.TRUE);
                ((n35) ml4Var).l(0.0f);
                break;
            default:
                mutableState.setValue(Boolean.TRUE);
                ((n35) ml4Var).l(0.0f);
                break;
        }
        return unit;
    }
}
