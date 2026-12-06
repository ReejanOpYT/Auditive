package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.auditive.app.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class x4 implements ta4 {
    public int A;
    public boolean B;
    public t4 D;
    public t4 E;
    public v4 F;
    public u4 G;
    public final Context i;
    public Context m;
    public t94 n;
    public final LayoutInflater o;
    public sa4 p;
    public va4 s;
    public w4 t;
    public Drawable u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;
    public final int q = R.layout.abc_action_menu_layout;
    public final int r = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray C = new SparseBooleanArray();
    public final az5 H = new az5(this);

    public x4(Context context) {
        this.i = context;
        this.o = LayoutInflater.from(context);
    }

    @Override // defpackage.ta4
    public final void a(t94 t94Var, boolean z) {
        g();
        t4 t4Var = this.E;
        if (t4Var != null && t4Var.b()) {
            t4Var.i.dismiss();
        }
        sa4 sa4Var = this.p;
        if (sa4Var != null) {
            sa4Var.a(t94Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View b(y94 y94Var, View view, ViewGroup viewGroup) {
        View actionView = y94Var.getActionView();
        if (actionView == null || y94Var.e()) {
            ua4 ua4Var = view instanceof ua4 ? (ua4) view : (ua4) this.o.inflate(this.r, viewGroup, false);
            ua4Var.a(y94Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) ua4Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.s);
            u4 u4Var = this.G;
            if (u4Var == null) {
                u4Var = new u4(this);
                this.G = u4Var;
            }
            actionMenuItemView.setPopupCallback(u4Var);
            actionView = (View) ua4Var;
        }
        actionView.setVisibility(y94Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof z4)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ta4
    public final boolean c(nw6 nw6Var) {
        boolean z;
        if (nw6Var.hasVisibleItems()) {
            nw6 nw6Var2 = nw6Var;
            while (true) {
                t94 t94Var = nw6Var2.z;
                if (t94Var == this.n) {
                    break;
                }
                nw6Var2 = (nw6) t94Var;
            }
            y94 y94Var = nw6Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.s;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof ua4) && ((ua4) childAt).getItemData() == y94Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                int size = nw6Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = nw6Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                t4 t4Var = new t4(this, this.m, nw6Var, view);
                this.E = t4Var;
                t4Var.g = z;
                ha4 ha4Var = t4Var.i;
                if (ha4Var != null) {
                    ha4Var.o(z);
                }
                t4 t4Var2 = this.E;
                if (!t4Var2.b()) {
                    if (t4Var2.e == null) {
                        ed0.l("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    t4Var2.d(0, 0, false, false);
                }
                sa4 sa4Var = this.p;
                if (sa4Var != null) {
                    sa4Var.D(nw6Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ta4
    public final boolean d() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        x4 x4Var = this;
        t94 t94Var = x4Var.n;
        if (t94Var != null) {
            arrayListL = t94Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = x4Var.A;
        int i3 = x4Var.z;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) x4Var.s;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            y94 y94Var = (y94) arrayListL.get(i4);
            int i7 = y94Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (x4Var.B && y94Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (x4Var.w && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = x4Var.C;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            y94 y94Var2 = (y94) arrayListL.get(i9);
            int i11 = y94Var2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = y94Var2.b;
            if (z3) {
                View viewB = x4Var.b(y94Var2, null, viewGroup);
                viewB.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewB.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                y94Var2.f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewB2 = x4Var.b(y94Var2, null, viewGroup);
                        viewB2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewB2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            y94 y94Var3 = (y94) arrayListL.get(i13);
                            if (y94Var3.b == i12) {
                                if ((y94Var3.x & 32) == 32) {
                                    i8++;
                                }
                                y94Var3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    y94Var2.f(z5);
                } else {
                    y94Var2.f(false);
                }
                i9++;
                i = 2;
                x4Var = this;
                z = true;
            }
            i9++;
            i = 2;
            x4Var = this;
            z = true;
        }
        return z;
    }

    @Override // defpackage.ta4
    public final boolean e(y94 y94Var) {
        return false;
    }

    @Override // defpackage.ta4
    public final void f(sa4 sa4Var) {
        throw null;
    }

    public final boolean g() {
        Object obj;
        v4 v4Var = this.F;
        if (v4Var != null && (obj = this.s) != null) {
            ((View) obj).removeCallbacks(v4Var);
            this.F = null;
            return true;
        }
        t4 t4Var = this.D;
        if (t4Var == null) {
            return false;
        }
        if (t4Var.b()) {
            t4Var.i.dismiss();
        }
        return true;
    }

    @Override // defpackage.ta4
    public final boolean h(y94 y94Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ta4
    public final void i() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.s;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            t94 t94Var = this.n;
            if (t94Var != null) {
                t94Var.i();
                ArrayList arrayListL = this.n.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    y94 y94Var = (y94) arrayListL.get(i2);
                    if ((y94Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        y94 itemData = childAt instanceof ua4 ? ((ua4) childAt).getItemData() : null;
                        View viewB = b(y94Var, childAt, viewGroup);
                        if (y94Var != itemData) {
                            viewB.setPressed(false);
                            viewB.jumpDrawablesToCurrentState();
                        }
                        if (viewB != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewB.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewB);
                            }
                            ((ViewGroup) this.s).addView(viewB, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.t) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.s).requestLayout();
        t94 t94Var2 = this.n;
        if (t94Var2 != null) {
            t94Var2.i();
            ArrayList arrayList2 = t94Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                z94 z94Var = ((y94) arrayList2.get(i3)).A;
            }
        }
        t94 t94Var3 = this.n;
        if (t94Var3 != null) {
            t94Var3.i();
            arrayList = t94Var3.j;
        }
        if (this.w && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((y94) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        w4 w4Var = this.t;
        if (z) {
            if (w4Var == null) {
                w4Var = new w4(this, this.i);
                this.t = w4Var;
            }
            ViewGroup viewGroup3 = (ViewGroup) w4Var.getParent();
            if (viewGroup3 != this.s) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.t);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.s;
                w4 w4Var2 = this.t;
                actionMenuView.getClass();
                z4 z4VarI = ActionMenuView.i();
                z4VarI.a = true;
                actionMenuView.addView(w4Var2, z4VarI);
            }
        } else if (w4Var != null) {
            Object parent = w4Var.getParent();
            Object obj = this.s;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.t);
            }
        }
        ((ActionMenuView) this.s).setOverflowReserved(this.w);
    }

    public final boolean j() {
        t4 t4Var = this.D;
        return t4Var != null && t4Var.b();
    }

    @Override // defpackage.ta4
    public final void k(Context context, t94 t94Var) {
        this.m = context;
        LayoutInflater.from(context);
        this.n = t94Var;
        Resources resources = context.getResources();
        if (!this.x) {
            this.w = true;
        }
        int i = 2;
        this.y = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.A = i;
        int measuredWidth = this.y;
        if (this.w) {
            if (this.t == null) {
                w4 w4Var = new w4(this, this.i);
                this.t = w4Var;
                if (this.v) {
                    w4Var.setImageDrawable(this.u);
                    this.u = null;
                    this.v = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.t.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.t.getMeasuredWidth();
        } else {
            this.t = null;
        }
        this.z = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean l() {
        t94 t94Var;
        byte b = 0;
        if (this.w && !j() && (t94Var = this.n) != null && this.s != null && this.F == null) {
            t94Var.i();
            if (!t94Var.j.isEmpty()) {
                v4 v4Var = new v4(this, new t4(this, this.m, this.n, this.t), b);
                this.F = v4Var;
                ((View) this.s).post(v4Var);
                return true;
            }
        }
        return false;
    }
}
