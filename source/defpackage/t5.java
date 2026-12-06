package defpackage;

import android.view.ActionMode;
import androidx.compose.runtime.MutableState;
import com.auditive.app.R;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class t5 implements ch1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.ch1
    public final void a() {
        byte b = this.a;
        Unit unit = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                r5 r5Var = ((m5) obj).a;
                if (r5Var != null) {
                    r5Var.O();
                    unit = Unit.a;
                }
                if (unit == null) {
                    ed0.l("Launcher has not been initialized");
                    break;
                }
                break;
            case 1:
                wd1 wd1Var = (wd1) obj;
                wd1Var.dismiss();
                wd1Var.r.e();
                break;
            case 2:
                mi5 mi5Var = (mi5) obj;
                mi5Var.e();
                mi5Var.setTag(R.id.view_tree_lifecycle_owner, null);
                mi5Var.A.removeViewImmediate(mi5Var);
                break;
            case 3:
                li liVar = (li) obj;
                oq6 oq6Var = liVar.e;
                s5 s5Var = oq6Var.h;
                if (s5Var != null) {
                    s5Var.e();
                }
                oq6Var.a();
                ActionMode actionMode = liVar.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                liVar.h = null;
                break;
            case 4:
                ((i10) obj).e();
                break;
            case 5:
                j30 j30Var = (j30) ((k30) obj).c.getValue();
                if (j30Var != null) {
                    j30Var.close();
                }
                break;
            case 6:
                me0 me0Var = ((kb7) obj).c;
                if (me0Var != null) {
                    me0Var.a(null);
                }
                break;
            case 7:
                ((s57) obj).m();
                break;
            case 8:
                ((zj3) obj).d = null;
                break;
            case 9:
                pk3 pk3Var = (pk3) obj;
                eg1 eg1Var = pk3Var.c;
                if (eg1Var != null) {
                    eg1Var.i = false;
                }
                pk3Var.c = null;
                break;
            case 10:
                kk3 kk3Var = (kk3) obj;
                kk3Var.f = true;
                kk3Var.d = 0;
                kk3Var.c();
                break;
            case 11:
                ((MutableState) obj).setValue(o90.g);
                break;
            case 12:
                oc4 oc4Var = (oc4) obj;
                oc4Var.dismiss();
                oc4Var.s.e();
                break;
            default:
                ((aj5) obj).e();
                break;
        }
    }
}
