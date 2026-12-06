package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class m14 {
    public tj a;
    public final /* synthetic */ o14 b;

    public m14(o14 o14Var) {
        this.b = o14Var;
    }

    public final void a(Drawable drawable) {
        o14 o14Var = this.b;
        ColorStateList colorStateList = o14Var.z;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(o14Var.D, colorStateList.getDefaultColor()));
        }
    }
}
