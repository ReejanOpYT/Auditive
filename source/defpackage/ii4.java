package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ii4 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ ld0 m;

    public /* synthetic */ ii4(ld0 ld0Var, byte b) {
        this.i = b;
        this.m = ld0Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        ld0 ld0Var = this.m;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                if (th instanceof CancellationException) {
                    ld0Var.h = true;
                }
                break;
            case 1:
                if (th instanceof CancellationException) {
                    ld0Var.h = true;
                }
                break;
            default:
                if (th instanceof CancellationException) {
                    ld0Var.h = true;
                }
                break;
        }
        return Unit.a;
    }
}
