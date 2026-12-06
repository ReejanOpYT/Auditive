package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bg6 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ MutableState m;

    public /* synthetic */ bg6(MutableState mutableState, byte b) {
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
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 1:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 2:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 3:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 4:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 5:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 6:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 7:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 8:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 9:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 10:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 11:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 12:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 13:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 14:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 15:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 16:
                mutableState.setValue(rh6.AUDIO);
                return unit;
            case 17:
                mutableState.setValue(rh6.APPEARANCE);
                return unit;
            case 18:
                mutableState.setValue(rh6.LIBRARY);
                return unit;
            case 19:
                mutableState.setValue("Preview");
                return unit;
            case 20:
                mutableState.setValue("Select");
                return unit;
            case 21:
                return (sh3) mutableState.getValue();
            case 22:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 23:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 24:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 25:
                mutableState.setValue(Boolean.TRUE);
                return unit;
            case 26:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 27:
                mutableState.setValue(Boolean.FALSE);
                return unit;
            case 28:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                return unit;
            default:
                mutableState.setValue(Boolean.TRUE);
                return unit;
        }
    }
}
