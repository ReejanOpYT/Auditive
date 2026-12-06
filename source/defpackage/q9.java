package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class q9 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ u9 i;
    public final /* synthetic */ r9 m;

    public q9(r9 r9Var, u9 u9Var) {
        this.m = r9Var;
        this.i = u9Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        r9 r9Var = this.m;
        DialogInterface.OnClickListener onClickListener = r9Var.h;
        u9 u9Var = this.i;
        onClickListener.onClick(u9Var.b, i);
        if (r9Var.i) {
            return;
        }
        u9Var.b.dismiss();
    }
}
