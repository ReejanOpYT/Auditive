package defpackage;

import kotlin.Unit;
import org.schabi.newpipe.extractor.stream.VideoStream;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lw7 implements qf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ cx7 m;

    public /* synthetic */ lw7(cx7 cx7Var, byte b) {
        this.i = b;
        this.m = cx7Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.i;
        Unit unit = Unit.a;
        cx7 cx7Var = this.m;
        switch (b) {
            case 0:
                cx7Var.h(true);
                break;
            case 1:
                cx7Var.k(VideoStream.RESOLUTION_UNKNOWN);
                break;
            case 2:
                cx7Var.j(VideoStream.RESOLUTION_UNKNOWN);
                break;
            default:
                cx7Var.e();
                break;
        }
        return unit;
    }
}
