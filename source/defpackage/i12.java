package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i12 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ MutableState m;

    public /* synthetic */ i12(MutableState mutableState, byte b) {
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
                mutableState.setValue(null);
                return unit;
            case 2:
                mutableState.setValue(null);
                return unit;
            case 3:
                mutableState.setValue(null);
                return unit;
            case 4:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 5:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 6:
                mutableState.setValue(null);
                return unit;
            case 7:
                jt2.i(mutableState, true);
                return unit;
            case 8:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 9:
                mutableState.setValue(null);
                return unit;
            case 10:
                mutableState.setValue(null);
                return unit;
            case 11:
                return (bk3) ((qf2) mutableState.getValue()).b();
            case 12:
                return new dl3((sf2) mutableState.getValue());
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
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 17:
                float[] fArr = ie4.a;
                return Long.valueOf(((Number) mutableState.getValue()).longValue());
            case 18:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 19:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 20:
                mutableState.setValue(null);
                return unit;
            case 21:
                sh3 sh3Var = (sh3) mutableState.getValue();
                if (sh3Var != null) {
                    return sh3Var;
                }
                f43.d("Required value was null.");
                lo0.n();
                return null;
            case 22:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 23:
                mutableState.setValue(null);
                return unit;
            case 24:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 25:
                mutableState.setValue(null);
                return unit;
            case 26:
                mutableState.setValue(null);
                return unit;
            case 27:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 28:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            default:
                mutableState.setValue(Boolean.TRUE);
                return unit;
        }
    }
}
