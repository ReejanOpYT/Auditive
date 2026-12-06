package defpackage;

import java.util.List;
import kotlin.Unit;
import org.mozilla.javascript.Context;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xf1 implements s72 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ bg1 m;

    public /* synthetic */ xf1(bg1 bg1Var, byte b) {
        this.i = b;
        this.m = bg1Var;
    }

    @Override // defpackage.s72
    public final Object emit(Object obj, cy0 cy0Var) {
        Object value;
        Object value2;
        wf1 wf1Var;
        byte b = this.i;
        Unit unit = Unit.a;
        bg1 bg1Var = this.m;
        switch (b) {
            case 0:
                zx7 zx7Var = (zx7) obj;
                iu6 iu6Var = bg1Var.f;
                do {
                    value = iu6Var.getValue();
                } while (!iu6Var.c(value, wf1.a((wf1) value, false, false, null, null, null, zx7Var.a(), false, 191)));
                break;
            default:
                List list = (List) obj;
                iu6 iu6Var2 = bg1Var.f;
                if (!list.isEmpty() || !((wf1) iu6Var2.getValue()).c.isEmpty()) {
                    do {
                        value2 = iu6Var2.getValue();
                        wf1Var = (wf1) value2;
                    } while (!iu6Var2.c(value2, wf1.a(wf1Var, !list.isEmpty() ? false : wf1Var.a, false, list, null, null, false, false, Context.VERSION_ECMASCRIPT)));
                }
                break;
        }
        return unit;
    }
}
