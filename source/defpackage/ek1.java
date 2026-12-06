package defpackage;

import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ek1 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ sf2 m;

    public /* synthetic */ ek1(sf2 sf2Var, byte b) {
        this.i = b;
        this.m = sf2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        of2 of2Var = of2.m;
        Unit unit = Unit.a;
        sf2 sf2Var = this.m;
        switch (b) {
            case 0:
                sf2Var.invoke("Auditive");
                break;
            case 1:
                sf2Var.invoke(VideoStream.RESOLUTION_UNKNOWN);
                break;
            case 2:
                sf2Var.invoke(0);
                break;
            case 3:
                sf2Var.invoke(of2Var);
                break;
            case 4:
                sf2Var.invoke(of2.i);
                break;
            case 5:
                sf2Var.invoke(of2Var);
                break;
            case 6:
                sf2Var.invoke(0);
                break;
            case 7:
                sf2Var.invoke(VideoStream.RESOLUTION_UNKNOWN);
                break;
            case 8:
                sf2Var.invoke(wf0.i);
                break;
            default:
                sf2Var.invoke(wf0.m);
                break;
        }
        return unit;
    }
}
