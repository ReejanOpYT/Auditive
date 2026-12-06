package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fi implements sf2 {
    public final /* synthetic */ byte i;
    public final /* synthetic */ li m;

    public /* synthetic */ fi(li liVar, byte b) {
        this.i = b;
        this.m = liVar;
    }

    @Override // defpackage.sf2
    public final Object invoke(Object obj) {
        byte b = this.i;
        Unit unit = Unit.a;
        li liVar = this.m;
        switch (b) {
            case 0:
                qf2 qf2Var = (qf2) obj;
                View view = liVar.a;
                Handler handler = view.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    qf2Var.b();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new nd(qf2Var, (byte) 2));
                    }
                }
                return unit;
            case 1:
                ActionMode actionMode = liVar.h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return unit;
            case 2:
                ActionMode actionMode2 = liVar.h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return unit;
            default:
                liVar.e.d();
                return new t5(liVar, (byte) 3);
        }
    }
}
