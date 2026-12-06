package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class nw6 extends t94 implements SubMenu {
    public final y94 A;
    public final t94 z;

    public nw6(Context context, t94 t94Var, y94 y94Var) {
        super(context);
        this.z = t94Var;
        this.A = y94Var;
    }

    @Override // defpackage.t94
    public final boolean d(y94 y94Var) {
        return this.z.d(y94Var);
    }

    @Override // defpackage.t94
    public final boolean e(t94 t94Var, MenuItem menuItem) {
        return super.e(t94Var, menuItem) || this.z.e(t94Var, menuItem);
    }

    @Override // defpackage.t94
    public final boolean f(y94 y94Var) {
        return this.z.f(y94Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.t94
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return gn4.l(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.t94
    public final t94 k() {
        return this.z.k();
    }

    @Override // defpackage.t94
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.t94
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.t94
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.t94, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.t94, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
