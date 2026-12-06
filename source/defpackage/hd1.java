package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ jd1 i;

    public hd1(jd1 jd1Var) {
        this.i = jd1Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        jd1 jd1Var = this.i;
        Dialog dialog = jd1Var.m0;
        if (dialog != null) {
            jd1Var.onDismiss(dialog);
        }
    }
}
