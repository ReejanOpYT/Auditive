package defpackage;

import com.auditive.app.playback.PlayableTrack;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ff2 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;
    public final /* synthetic */ ut2 n;

    public /* synthetic */ ff2(sf2 sf2Var, ut2 ut2Var, byte b) {
        this.i = b;
        this.m = sf2Var;
        this.n = ut2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        ut2 ut2Var = this.n;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke(new PlayableTrack(ut2Var.a, ut2Var.b, (String) null, ut2Var.c, (String) null, (String) null, (String) null, (String) null, (Long) null, 484, (DefaultConstructorMarker) null));
                break;
            default:
                sf2Var.invoke(new PlayableTrack(ut2Var.a, ut2Var.b, (String) null, ut2Var.c, (String) null, (String) null, (String) null, (String) null, (Long) null, 484, (DefaultConstructorMarker) null));
                break;
        }
        return unit;
    }
}
