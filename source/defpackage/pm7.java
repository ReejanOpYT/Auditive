package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class pm7 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public pm7(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        qm7 qm7Var = new qm7();
        qm7Var.i = (VectorDrawable) this.a.newDrawable();
        return qm7Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        qm7 qm7Var = new qm7();
        qm7Var.i = (VectorDrawable) this.a.newDrawable(resources);
        return qm7Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        qm7 qm7Var = new qm7();
        qm7Var.i = (VectorDrawable) this.a.newDrawable(resources, theme);
        return qm7Var;
    }
}
