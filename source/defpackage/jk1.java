package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jk1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ MutableState n;

    public /* synthetic */ jk1(sf2 sf2Var, MutableState mutableState, byte b) {
        this.i = b;
        this.m = sf2Var;
        this.n = mutableState;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        MutableState mutableState = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke((String) mutableState.getValue());
                break;
            default:
                if (!((Boolean) mutableState.getValue()).booleanValue()) {
                    sf2Var.invoke(of2.i);
                } else {
                    mutableState.setValue(Boolean.FALSE);
                }
                break;
        }
        return unit;
    }
}
