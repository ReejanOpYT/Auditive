package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class aa4 extends FrameLayout implements mn0 {
    public final CollapsibleActionView i;

    /* JADX WARN: Multi-variable type inference failed */
    public aa4(View view) {
        super(view.getContext());
        this.i = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // defpackage.mn0
    public final void onActionViewCollapsed() {
        this.i.onActionViewCollapsed();
    }

    @Override // defpackage.mn0
    public final void onActionViewExpanded() {
        this.i.onActionViewExpanded();
    }
}
