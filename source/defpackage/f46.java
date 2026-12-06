package defpackage;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class f46 implements g46 {
    public final ScrollFeedbackProvider i;

    public f46(NestedScrollView nestedScrollView) {
        this.i = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // defpackage.g46
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.i.onScrollLimit(i, i2, i3, z);
    }

    @Override // defpackage.g46
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.i.onScrollProgress(i, i2, i3, i4);
    }
}
