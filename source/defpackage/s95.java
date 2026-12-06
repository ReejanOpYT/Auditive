package defpackage;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s95 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ MutableState m;

    public /* synthetic */ s95(MutableState mutableState, byte b) {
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
                break;
            case 1:
                mutableState.setValue(null);
                break;
            case 2:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 3:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 4:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 5:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 6:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 7:
                mutableState.setValue(Boolean.valueOf(!((Boolean) mutableState.getValue()).booleanValue()));
                break;
            case 8:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 9:
                mutableState.setValue(null);
                break;
            case 10:
                mutableState.setValue(Boolean.TRUE);
                break;
            case 11:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 12:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 13:
                be1.u(mutableState, false);
                break;
            case 14:
                mutableState.setValue(VideoStream.RESOLUTION_UNKNOWN);
                break;
            case 15:
                mutableState.setValue(null);
                break;
            case 16:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 17:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 18:
                mutableState.setValue(wt1.i);
                break;
            case 19:
                mt.s(mutableState, true);
                break;
            case 20:
                mt.s(mutableState, false);
                break;
            case 21:
                mutableState.setValue(null);
                break;
            case 22:
                mutableState.setValue(Boolean.FALSE);
                break;
            case 23:
                mutableState.setValue(zy1.i);
                break;
            case 24:
                mt.p(mutableState, true);
                break;
            case 25:
                mt.p(mutableState, false);
                break;
            case 26:
                mutableState.setValue(zy1.m);
                break;
            case 27:
                mutableState.setValue(null);
                break;
            case 28:
                mutableState.setValue(null);
                break;
            default:
                mutableState.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
