package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class h3 extends ClickableSpan {
    public final int i;
    public final u3 m;
    public final int n;

    public h3(int i, u3 u3Var, int i2) {
        this.i = i;
        this.m = u3Var;
        this.n = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.i);
        this.m.a.performAction(this.n, bundle);
    }
}
