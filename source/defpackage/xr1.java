package defpackage;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class xr1 implements ch1 {
    public final /* synthetic */ at5 a;

    public xr1(at5 at5Var) {
        this.a = at5Var;
    }

    @Override // defpackage.ch1
    public final void a() {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                View view = (View) this.a.i;
                if (view != null) {
                    view.setRenderEffect(null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
