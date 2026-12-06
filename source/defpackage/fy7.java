package defpackage;

import android.webkit.ValueCallback;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class fy7 implements ValueCallback {
    public final /* synthetic */ me0 a;

    public fy7(me0 me0Var) {
        this.a = me0Var;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Boolean bool = (Boolean) obj;
        me0 me0Var = this.a;
        if (me0Var.s() instanceof bu4) {
            me0Var.resumeWith(bool);
        }
    }
}
