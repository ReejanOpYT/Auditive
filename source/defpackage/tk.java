package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class tk extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public tk(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        uk ukVar = new uk(null);
        Drawable drawableNewDrawable = this.a.newDrawable();
        ukVar.i = drawableNewDrawable;
        drawableNewDrawable.setCallback(ukVar.q);
        return ukVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        uk ukVar = new uk(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources);
        ukVar.i = drawableNewDrawable;
        drawableNewDrawable.setCallback(ukVar.q);
        return ukVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        uk ukVar = new uk(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources, theme);
        ukVar.i = drawableNewDrawable;
        drawableNewDrawable.setCallback(ukVar.q);
        return ukVar;
    }
}
