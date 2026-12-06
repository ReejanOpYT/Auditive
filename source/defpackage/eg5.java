package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eg5 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ MutableState m;

    public /* synthetic */ eg5(MutableState mutableState, byte b) {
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
                mutableState.setValue(Boolean.TRUE);
                break;
            case 1:
                mutableState.setValue(null);
                break;
            case 2:
                mutableState.setValue(null);
                break;
            case 3:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 4:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 5:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 6:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 7:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 8:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 9:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 10:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 11:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 12:
                mutableState.setValue(rh6.LAST_FM);
                break;
            case 13:
                mutableState.setValue(rh6.YOUTUBE);
                break;
            case 14:
                mutableState.setValue(rh6.DATA_BACKUP);
                break;
            case 15:
                mutableState.setValue(rh6.ABOUT);
                break;
            case 16:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 17:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 18:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 19:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 20:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 21:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 22:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 23:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 24:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 25:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 26:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 27:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 28:
                mutableState.setValue(Boolean.FALSE);
                break;
            default:
                mutableState.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
