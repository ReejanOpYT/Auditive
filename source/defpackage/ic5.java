package defpackage;

import com.auditive.app.playback.PlayableTrack;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ic5 extends uy6 implements ig2 {
    public final /* synthetic */ byte i;
    public boolean m;
    public /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ic5(int i, cy0 cy0Var, byte b) {
        super(i, cy0Var);
        this.i = b;
    }

    @Override // defpackage.ig2
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.i;
        Unit unit = Unit.a;
        int i = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ic5 ic5Var = new ic5(i, (cy0) obj3, (byte) 0);
                ic5Var.n = (PlayableTrack) obj;
                ic5Var.m = zBooleanValue;
                return ic5Var.invokeSuspend(unit);
            default:
                ((Boolean) obj2).getClass();
                ic5 ic5Var2 = new ic5(i, (cy0) obj3, (byte) 1);
                ic5Var2.n = (kp5) obj;
                return ic5Var2.invokeSuspend(unit);
        }
    }

    @Override // defpackage.s20
    public final Object invokeSuspend(Object obj) {
        switch (this.i) {
            case 0:
                PlayableTrack playableTrack = (PlayableTrack) this.n;
                boolean z = this.m;
                mt.R(obj);
                return new Pair(playableTrack, Boolean.valueOf(z));
            default:
                boolean z2 = this.m;
                if (z2) {
                    if (z2) {
                        mt.R(obj);
                        return obj;
                    }
                    ed0.l("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mt.R(obj);
                kp5 kp5Var = (kp5) this.n;
                this.m = true;
                Object objA = kp5Var.a(this);
                vz0 vz0Var = vz0.i;
                return objA == vz0Var ? vz0Var : objA;
        }
    }
}
