package defpackage;

import android.content.Context;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pa4 extends wp3 implements x94 {
    public az5 L;

    @Override // defpackage.wp3
    public final lq1 a(Context context, boolean z) {
        oa4 oa4Var = new oa4(context, z);
        oa4Var.setHoverListener(this);
        return oa4Var;
    }

    @Override // defpackage.x94
    public final void e(t94 t94Var, MenuItem menuItem) {
        az5 az5Var = this.L;
        if (az5Var != null) {
            az5Var.e(t94Var, menuItem);
        }
    }

    @Override // defpackage.x94
    public final void t(t94 t94Var, y94 y94Var) {
        az5 az5Var = this.L;
        if (az5Var != null) {
            az5Var.t(t94Var, y94Var);
        }
    }
}
