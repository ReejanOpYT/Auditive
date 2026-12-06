package defpackage;

import androidx.compose.runtime.MutableState;
import com.auditive.app.playback.PlayableTrack;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q8 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ dp2 m;
    public final /* synthetic */ PlayableTrack n;
    public final /* synthetic */ MutableState o;

    public /* synthetic */ q8(dp2 dp2Var, PlayableTrack playableTrack, MutableState mutableState, byte b) {
        this.i = b;
        this.m = dp2Var;
        this.n = playableTrack;
        this.o = mutableState;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        PlayableTrack playableTrack = this.n;
        MutableState mutableState = this.o;
        dp2 dp2Var = this.m;
        switch (b) {
            case 0:
                ((k75) dp2Var).a(0);
                mutableState.setValue(playableTrack);
                break;
            default:
                ((k75) dp2Var).a(0);
                mutableState.setValue(playableTrack);
                break;
        }
        return unit;
    }
}
