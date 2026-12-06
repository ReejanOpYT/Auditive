package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class es0 extends ClickableSpan {
    public final mo3 i;

    public es0(mo3 mo3Var) {
        this.i = mo3Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.i.getClass();
    }
}
