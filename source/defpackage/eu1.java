package defpackage;

import io.ktor.client.engine.cio.EndpointKt;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eu1 implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ rt6 m;

    public /* synthetic */ eu1(rt6 rt6Var, byte b) {
        this.i = b;
        this.m = rt6Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        rt6 rt6Var = this.m;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                return EndpointKt.setupTimeout$lambda$0(rt6Var, th);
            default:
                rt6Var.e(null);
                return Unit.a;
        }
    }
}
