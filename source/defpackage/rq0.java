package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class rq0 extends ig3 implements qf2 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ rq2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rq0(rq2 rq2Var, byte b) {
        super(0);
        this.m = b;
        this.n = rq2Var;
    }

    @Override // defpackage.qf2
    public final Object b() {
        byte b = this.m;
        byte b2 = 1;
        rq2 rq2Var = this.n;
        switch (b) {
            case 0:
                return new x16(rq2Var.getApplication(), rq2Var, rq2Var.getIntent() != null ? rq2Var.getIntent().getExtras() : null);
            case 1:
                rq2Var.reportFullyDrawn();
                return Unit.a;
            case 2:
                return new pf2(rq2Var.q, new rq0(rq2Var, b2));
            default:
                dx4 dx4Var = new dx4(new gq0(rq2Var, b2));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (ua3.m(Looper.myLooper(), Looper.getMainLooper())) {
                        rq2Var.i.a(new kq0(dx4Var, rq2Var));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new re(rq2Var, dx4Var, (byte) 2));
                    }
                }
                return dx4Var;
        }
    }
}
