package defpackage;

import androidx.compose.runtime.MutableState;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g8 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ MutableState m;

    public /* synthetic */ g8(MutableState mutableState, byte b) {
        this.i = b;
        this.m = mutableState;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        MutableState mutableState = this.m;
        switch (b) {
            case 0:
                mutableState.setValue(null);
                return unit;
            case 1:
                sh3 sh3Var = (sh3) mutableState.getValue();
                if (sh3Var != null) {
                    return sh3Var;
                }
                f43.d("Required value was null.");
                lo0.n();
                return null;
            case 2:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                return unit;
            case 3:
                mutableState.setValue(null);
                return unit;
            case 4:
                sh3 sh3Var2 = (sh3) mutableState.getValue();
                if (sh3Var2 != null) {
                    return sh3Var2;
                }
                f43.d("Required value was null.");
                lo0.n();
                return null;
            case 5:
                if (mutableState != null) {
                    return (List) mutableState.getValue();
                }
                return null;
            case 6:
                Boolean bool = (Boolean) mutableState.getValue();
                bool.booleanValue();
                return bool;
            case 7:
                mutableState.setValue(null);
                return unit;
            case 8:
                ec1.l(mutableState, true);
                return unit;
            case 9:
                ec1.l(mutableState, true);
                return unit;
            case 10:
                ec1.l(mutableState, false);
                return unit;
            case 11:
                ec1.C(mutableState);
                return unit;
            case 12:
                ec1.C(mutableState);
                return unit;
            case 13:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 14:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 15:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 16:
                mutableState.setValue(null);
                return unit;
            case 17:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 18:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 19:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 20:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                return unit;
            case 21:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 22:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 23:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                return unit;
            case 24:
                mutableState.setValue(null);
                return unit;
            case 25:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 26:
                ec1.w(mutableState, false);
                return unit;
            case 27:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 28:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            default:
                mutableState.setValue(null);
                return unit;
        }
    }
}
