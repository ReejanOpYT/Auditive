package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class n64 extends Animation {
    public final /* synthetic */ byte i;
    public final /* synthetic */ int m;
    public final /* synthetic */ int n;
    public final /* synthetic */ View o;

    public /* synthetic */ n64(int i, int i2, View view, byte b) {
        this.i = b;
        this.m = i;
        this.n = i2;
        this.o = view;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        byte b = this.i;
        View view = this.o;
        int i = this.n;
        int i2 = this.m;
        switch (b) {
            case 0:
                u64.p(view, i2 - ((int) ((i2 - i) * f)));
                break;
            default:
                int i3 = i + ((int) ((i2 - i) * f));
                int i4 = p74.e0;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = i3;
                view.setLayoutParams(layoutParams);
                break;
        }
    }
}
