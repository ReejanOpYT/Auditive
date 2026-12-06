package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class ro implements AdapterView.OnItemClickListener {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object m;

    public /* synthetic */ ro(Object obj, byte b) {
        this.i = b;
        this.m = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        byte b = this.i;
        Object obj = this.m;
        switch (b) {
            case 0:
                to toVar = (to) obj;
                wo woVar = toVar.P;
                woVar.setSelection(i);
                if (woVar.getOnItemClickListener() != null) {
                    woVar.performItemClick(view, i, toVar.M.getItemId(i));
                }
                toVar.dismiss();
                break;
            case 1:
                h14 h14Var = (h14) obj;
                wp3 wp3Var = h14Var.p;
                if (i < 0) {
                    item = !wp3Var.K.isShowing() ? null : wp3Var.n.getSelectedItem();
                } else {
                    item = h14Var.getAdapter().getItem(i);
                }
                h14Var.b(item);
                AdapterView.OnItemClickListener onItemClickListener = h14Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !wp3Var.K.isShowing() ? null : wp3Var.n.getSelectedView();
                        i = !wp3Var.K.isShowing() ? -1 : wp3Var.n.getSelectedItemPosition();
                        j = !wp3Var.K.isShowing() ? Long.MIN_VALUE : wp3Var.n.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(wp3Var.n, view, i, j);
                }
                wp3Var.dismiss();
                break;
            default:
                ((SearchView) obj).l(i);
                break;
        }
    }
}
