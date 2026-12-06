package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class jn extends tl6 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jn(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // defpackage.tl6, defpackage.qp7
    public void b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((hn) obj).m.y.setVisibility(0);
                break;
            case 1:
                sn snVar = (sn) obj;
                snVar.y.setVisibility(0);
                if (snVar.y.getParent() instanceof View) {
                    View view = (View) snVar.y.getParent();
                    WeakHashMap weakHashMap = vo7.a;
                    mo7.c(view);
                }
                break;
        }
    }

    @Override // defpackage.qp7
    public final void c() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                sn snVar = ((hn) obj).m;
                snVar.y.setAlpha(1.0f);
                snVar.B.d(null);
                snVar.B = null;
                break;
            case 1:
                sn snVar2 = (sn) obj;
                snVar2.y.setAlpha(1.0f);
                snVar2.B.d(null);
                snVar2.B = null;
                break;
            default:
                sn snVar3 = (sn) ((v63) obj).n;
                snVar3.y.setVisibility(8);
                PopupWindow popupWindow = snVar3.z;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (snVar3.y.getParent() instanceof View) {
                    View view = (View) snVar3.y.getParent();
                    WeakHashMap weakHashMap = vo7.a;
                    mo7.c(view);
                }
                snVar3.y.e();
                snVar3.B.d(null);
                snVar3.B = null;
                ViewGroup viewGroup = snVar3.E;
                WeakHashMap weakHashMap2 = vo7.a;
                mo7.c(viewGroup);
                break;
        }
    }
}
