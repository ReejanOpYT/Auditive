package defpackage;

import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hh implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ mi5 m;

    public /* synthetic */ hh(mi5 mi5Var, byte b) {
        this.i = b;
        this.m = mi5Var;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        mi5 mi5Var = this.m;
        switch (b) {
            case 0:
                sh3 sh3VarB = ((sh3) obj).B();
                sh3VarB.getClass();
                mi5Var.q(sh3VarB);
                break;
            case 1:
                mi5Var.m187setPopupContentSizefhxjrPA((j83) obj);
                mi5Var.r();
                break;
            default:
                qf2 qf2Var = (qf2) obj;
                Handler handler = mi5Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = mi5Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new nd(qf2Var, (byte) 5));
                    }
                } else {
                    qf2Var.b();
                }
                break;
        }
        return unit;
    }
}
