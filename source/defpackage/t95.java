package defpackage;

import androidx.compose.runtime.MutableState;
import java.util.Set;
import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t95 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ gg2 m;
    public final /* synthetic */ MutableState n;
    public final /* synthetic */ MutableState o;
    public final /* synthetic */ MutableState p;

    public /* synthetic */ t95(gg2 gg2Var, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, byte b) {
        this.i = b;
        this.m = gg2Var;
        this.n = mutableState;
        this.o = mutableState2;
        this.p = mutableState3;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        MutableState mutableState = this.p;
        MutableState mutableState2 = this.o;
        MutableState mutableState3 = this.n;
        gg2 gg2Var = this.m;
        switch (b) {
            case 0:
                gg2Var.invoke((Set) mutableState3.getValue(), (Set) mutableState2.getValue());
                mutableState.setValue(null);
                break;
            default:
                gg2Var.invoke((String) mutableState3.getValue(), (String) mutableState2.getValue());
                mutableState3.setValue(VideoStream.RESOLUTION_UNKNOWN);
                mutableState2.setValue(VideoStream.RESOLUTION_UNKNOWN);
                mutableState.setValue(Boolean.FALSE);
                break;
        }
        return unit;
    }
}
