package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.auditive.app.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public final class dg0 extends ha4 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public int A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public boolean G;
    public sa4 H;
    public ViewTreeObserver I;
    public PopupWindow.OnDismissListener J;
    public boolean K;
    public final Context m;
    public final int n;
    public final int o;
    public final boolean p;
    public final Handler q;
    public View y;
    public View z;
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final lo t = new lo(this, 2);
    public final yf u = new yf(this, 1);
    public final az5 v = new az5(this);
    public int w = 0;
    public int x = 0;
    public boolean F = false;

    public dg0(Context context, View view, int i, boolean z) {
        this.m = context;
        this.y = view;
        this.o = i;
        this.p = z;
        WeakHashMap weakHashMap = vo7.a;
        this.A = view.getLayoutDirection() == 1 ? (byte) 0 : (byte) 1;
        Resources resources = context.getResources();
        this.n = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.q = new Handler();
    }

    @Override // defpackage.ta4
    public final void a(t94 t94Var, boolean z) {
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (t94Var == ((cg0) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((cg0) arrayList.get(i2)).b.c(false);
        }
        cg0 cg0Var = (cg0) arrayList.remove(i);
        t94 t94Var2 = cg0Var.b;
        pa4 pa4Var = cg0Var.a;
        eo eoVar = pa4Var.K;
        t94Var2.r(this);
        if (this.K) {
            la4.b(eoVar, null);
            eoVar.setAnimationStyle(0);
        }
        pa4Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.A = ((cg0) arrayList.get(size2 - 1)).c;
        } else {
            View view = this.y;
            WeakHashMap weakHashMap = vo7.a;
            this.A = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((cg0) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        sa4 sa4Var = this.H;
        if (sa4Var != null) {
            sa4Var.a(t94Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.I;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.I.removeGlobalOnLayoutListener(this.t);
            }
            this.I = null;
        }
        this.z.removeOnAttachStateChangeListener(this.u);
        this.J.onDismiss();
    }

    @Override // defpackage.il6
    public final boolean b() {
        ArrayList arrayList = this.s;
        return arrayList.size() > 0 && ((cg0) arrayList.get(0)).a.K.isShowing();
    }

    @Override // defpackage.ta4
    public final boolean c(nw6 nw6Var) {
        for (cg0 cg0Var : this.s) {
            if (nw6Var == cg0Var.b) {
                cg0Var.a.n.requestFocus();
                return true;
            }
        }
        if (!nw6Var.hasVisibleItems()) {
            return false;
        }
        l(nw6Var);
        sa4 sa4Var = this.H;
        if (sa4Var != null) {
            sa4Var.D(nw6Var);
        }
        return true;
    }

    @Override // defpackage.ta4
    public final boolean d() {
        return false;
    }

    @Override // defpackage.il6
    public final void dismiss() {
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        if (size > 0) {
            cg0[] cg0VarArr = (cg0[]) arrayList.toArray(new cg0[size]);
            for (int i = size - 1; i >= 0; i--) {
                cg0 cg0Var = cg0VarArr[i];
                if (cg0Var.a.K.isShowing()) {
                    cg0Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.ta4
    public final void f(sa4 sa4Var) {
        this.H = sa4Var;
    }

    @Override // defpackage.il6
    public final void g() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.r;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            u((t94) it.next());
        }
        arrayList.clear();
        View view = this.y;
        this.z = view;
        if (view != null) {
            boolean z = this.I == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.I = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.t);
            }
            this.z.addOnAttachStateChangeListener(this.u);
        }
    }

    @Override // defpackage.ta4
    public final void i() {
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((cg0) it.next()).a.n.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((q94) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.il6
    public final lq1 j() {
        ArrayList arrayList = this.s;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((cg0) oj5.f(arrayList, 1)).a.n;
    }

    @Override // defpackage.ha4
    public final void l(t94 t94Var) {
        t94Var.b(this, this.m);
        if (b()) {
            u(t94Var);
        } else {
            this.r.add(t94Var);
        }
    }

    @Override // defpackage.ha4
    public final void n(View view) {
        if (this.y != view) {
            this.y = view;
            int i = this.w;
            WeakHashMap weakHashMap = vo7.a;
            this.x = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.ha4
    public final void o(boolean z) {
        this.F = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        cg0 cg0Var;
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                cg0Var = null;
                break;
            }
            cg0Var = (cg0) arrayList.get(i);
            if (!cg0Var.a.K.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (cg0Var != null) {
            cg0Var.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.ha4
    public final void p(int i) {
        if (this.w != i) {
            this.w = i;
            View view = this.y;
            WeakHashMap weakHashMap = vo7.a;
            this.x = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // defpackage.ha4
    public final void q(int i) {
        this.B = true;
        this.D = i;
    }

    @Override // defpackage.ha4
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.J = onDismissListener;
    }

    @Override // defpackage.ha4
    public final void s(boolean z) {
        this.G = z;
    }

    @Override // defpackage.ha4
    public final void t(int i) {
        this.C = true;
        this.E = i;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0146  */
    public final void u(t94 t94Var) {
        boolean z;
        int i;
        View childAt;
        cg0 cg0Var;
        int i2;
        int i3;
        MenuItem item;
        q94 q94Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.m;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        q94 q94Var2 = new q94(t94Var, layoutInflaterFrom, this.p, R.layout.abc_cascading_menu_item_layout);
        int i4 = 1;
        if (!b() && this.F) {
            q94Var2.n = true;
        } else if (b()) {
            int size = t94Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = t94Var.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            q94Var2.n = z;
        }
        int iM = ha4.m(q94Var2, context, this.n);
        pa4 pa4Var = new pa4(context, null, this.o, 0);
        pa4Var.L = this.v;
        pa4Var.A = this;
        eo eoVar = pa4Var.K;
        eoVar.setOnDismissListener(this);
        pa4Var.z = this.y;
        pa4Var.w = this.x;
        pa4Var.J = true;
        eoVar.setFocusable(true);
        eoVar.setInputMethodMode(2);
        pa4Var.p(q94Var2);
        pa4Var.q(iM);
        pa4Var.w = this.x;
        ArrayList arrayList = this.s;
        if (arrayList.size() > 0) {
            cg0Var = (cg0) oj5.f(arrayList, 1);
            t94 t94Var2 = cg0Var.b;
            int size2 = t94Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i = i4;
                    item = null;
                    break;
                }
                item = t94Var2.getItem(i6);
                if (item.hasSubMenu()) {
                    i = i4;
                    if (t94Var == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i4;
                }
                i6++;
                i4 = i;
            }
            if (item == null) {
                childAt = null;
            } else {
                lq1 lq1Var = cg0Var.a.n;
                ListAdapter adapter = lq1Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    q94Var = (q94) headerViewListAdapter.getWrappedAdapter();
                } else {
                    q94Var = (q94) adapter;
                    headersCount = 0;
                }
                int count = q94Var.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == q94Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                childAt = (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - lq1Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < lq1Var.getChildCount()) ? lq1Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            i = 1;
            childAt = null;
            cg0Var = null;
        }
        if (childAt != null) {
            ma4.a(eoVar, false);
            la4.a(eoVar, null);
            lq1 lq1Var2 = ((cg0) arrayList.get(arrayList.size() - 1)).a.n;
            int[] iArr = new int[2];
            lq1Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.z.getWindowVisibleDisplayFrame(rect);
            if (this.A == i) {
                if (lq1Var2.getWidth() + iArr[0] + iM > rect.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.A = i2;
            pa4Var.z = childAt;
            if ((this.x & 5) != 5) {
                i3 = 0;
                iM = z2 ? childAt.getWidth() : 0 - iM;
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
                iM = 0 - childAt.getWidth();
            }
            pa4Var.q = iM;
            pa4Var.v = true;
            pa4Var.u = true;
            pa4Var.l(i3);
        } else {
            if (this.B) {
                pa4Var.q = this.D;
            }
            if (this.C) {
                pa4Var.l(this.E);
            }
            Rect rect2 = this.i;
            pa4Var.I = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new cg0(pa4Var, t94Var, this.A));
        pa4Var.g();
        lq1 lq1Var3 = pa4Var.n;
        lq1Var3.setOnKeyListener(this);
        if (cg0Var == null && this.G && t94Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) lq1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(t94Var.m);
            lq1Var3.addHeaderView(frameLayout, null, false);
            pa4Var.g();
        }
    }
}
