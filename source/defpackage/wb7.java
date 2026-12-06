package defpackage;

import com.auditive.app.playback.PlayableTrack;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wb7 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ PlayableTrack n;
    public final /* synthetic */ qf2 o;

    public /* synthetic */ wb7(sf2 sf2Var, PlayableTrack playableTrack, qf2 qf2Var, byte b) {
        this.i = b;
        this.m = sf2Var;
        this.n = playableTrack;
        this.o = qf2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        qf2 qf2Var = this.o;
        PlayableTrack playableTrack = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke(playableTrack);
                qf2Var.b();
                break;
            case 1:
                sf2Var.invoke(playableTrack);
                qf2Var.b();
                break;
            default:
                sf2Var.invoke(playableTrack);
                qf2Var.b();
                break;
        }
        return unit;
    }
}
