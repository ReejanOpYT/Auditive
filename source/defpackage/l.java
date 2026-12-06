package defpackage;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements qp7 {
    public boolean a = false;
    public byte b;
    public final /* synthetic */ ActionBarContextView c;

    public l(ActionBarContextView actionBarContextView) {
        this.c = actionBarContextView;
    }

    @Override // defpackage.qp7
    public final void a() {
        this.a = true;
    }

    @Override // defpackage.qp7
    public final void b() {
        super/*android.view.View*/.setVisibility(0);
        this.a = false;
    }

    @Override // defpackage.qp7
    public final void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = this.c;
        actionBarContextView.q = null;
        super/*android.view.View*/.setVisibility(this.b);
    }
}
