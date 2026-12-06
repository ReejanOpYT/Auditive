package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fs5 {
    public q84 a;
    public RecyclerView b;
    public final pb4 c;
    public final pb4 d;
    public boolean e;
    public boolean f;
    public final boolean g;
    public final boolean h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;

    public fs5() {
        ds5 ds5Var = new ds5(this, (byte) 0);
        ds5 ds5Var2 = new ds5(this, (byte) 1);
        this.c = new pb4(ds5Var);
        this.d = new pb4(ds5Var2);
        this.e = false;
        this.f = false;
        this.g = true;
        this.h = true;
    }

    public static int G(View view) {
        return ((gs5) view.getLayoutParams()).a.b();
    }

    public static es5 H(Context context, AttributeSet attributeSet, int i, int i2) {
        es5 es5Var = new es5();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, no5.a, i, i2);
        es5Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        es5Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        es5Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        es5Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return es5Var;
    }

    public static boolean L(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    public static void M(View view, int i, int i2, int i3, int i4) {
        gs5 gs5Var = (gs5) view.getLayoutParams();
        Rect rect = gs5Var.b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) gs5Var).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) gs5Var).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) gs5Var).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) gs5Var).bottomMargin);
    }

    public static int f(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i2, i3) : size;
        }
        return Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int v(boolean z, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                i2 = 0;
                i4 = 0;
            } else {
                i4 = iMax;
            }
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 == -1) {
            i4 = iMax;
        } else if (i4 != -2) {
            i2 = 0;
            i4 = 0;
        } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
            i4 = iMax;
            i2 = Integer.MIN_VALUE;
        } else {
            i4 = iMax;
            i2 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    public static int y(View view) {
        Rect rect = ((gs5) view.getLayoutParams()).b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public static int z(View view) {
        Rect rect = ((gs5) view.getLayoutParams()).b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public final int A() {
        RecyclerView recyclerView = this.b;
        yr5 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.a();
        }
        return 0;
    }

    public final int B() {
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = vo7.a;
        return recyclerView.getLayoutDirection();
    }

    public final int C() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int E() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int F() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int I(ls5 ls5Var, ps5 ps5Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.v == null || !d()) {
            return 1;
        }
        return this.b.v.a();
    }

    public final void J(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((gs5) view.getLayoutParams()).b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.b.u;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean K() {
        return true;
    }

    public void N(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iY = recyclerView.p.y();
            for (int i2 = 0; i2 < iY; i2++) {
                recyclerView.p.x(i2).offsetLeftAndRight(i);
            }
        }
    }

    public void O(int i) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            int iY = recyclerView.p.y();
            for (int i2 = 0; i2 < iY; i2++) {
                recyclerView.p.x(i2).offsetTopAndBottom(i);
            }
        }
    }

    public void P(RecyclerView recyclerView) {
    }

    public void Q(RecyclerView recyclerView) {
    }

    public abstract View R(View view, int i, ls5 ls5Var, ps5 ps5Var);

    public void S(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.b;
        ls5 ls5Var = recyclerView.m;
        ps5 ps5Var = recyclerView.m0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        yr5 yr5Var = this.b.v;
        if (yr5Var != null) {
            accessibilityEvent.setItemCount(yr5Var.a());
        }
    }

    public void T(ls5 ls5Var, ps5 ps5Var, View view, u3 u3Var) {
        u3Var.h(t3.a(false, d() ? G(view) : 0, 1, c() ? G(view) : 0, 1));
    }

    public final void U(View view, u3 u3Var) {
        ss5 ss5VarE = RecyclerView.E(view);
        if (ss5VarE == null || ss5VarE.g()) {
            return;
        }
        q84 q84Var = this.a;
        if (((ArrayList) q84Var.o).contains(ss5VarE.a)) {
            return;
        }
        RecyclerView recyclerView = this.b;
        T(recyclerView.m, recyclerView.m0, view, u3Var);
    }

    public void V(int i, int i2) {
    }

    public void W() {
    }

    public void X(int i, int i2) {
    }

    public void Y(int i, int i2) {
    }

    public void Z(int i, int i2) {
    }

    public final void a(View view, int i, boolean z) {
        ss5 ss5VarE = RecyclerView.E(view);
        if (z || ss5VarE.g()) {
            bm6 bm6Var = (bm6) this.b.q.m;
            ap7 ap7VarA = (ap7) bm6Var.get(ss5VarE);
            if (ap7VarA == null) {
                ap7VarA = ap7.a();
                bm6Var.put(ss5VarE, ap7VarA);
            }
            ap7VarA.a |= 1;
        } else {
            this.b.q.l(ss5VarE);
        }
        gs5 gs5Var = (gs5) view.getLayoutParams();
        if (ss5VarE.o() || ss5VarE.h()) {
            if (ss5VarE.h()) {
                ss5VarE.m.j(ss5VarE);
            } else {
                ss5VarE.i &= -33;
            }
            this.a.q(view, i, view.getLayoutParams(), false);
        } else {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.b;
            q84 q84Var = this.a;
            if (parent == recyclerView) {
                pj0 pj0Var = (pj0) q84Var.n;
                int iIndexOfChild = ((xr5) q84Var.m).a.indexOfChild(view);
                int iB = (iIndexOfChild == -1 || pj0Var.E(iIndexOfChild)) ? -1 : iIndexOfChild - pj0Var.B(iIndexOfChild);
                if (i == -1) {
                    i = this.a.y();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.b.indexOfChild(view) + this.b.v());
                }
                if (iB != i) {
                    fs5 fs5Var = this.b.w;
                    View viewT = fs5Var.t(iB);
                    if (viewT == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + fs5Var.b.toString());
                    }
                    fs5Var.t(iB);
                    fs5Var.a.u(iB);
                    gs5 gs5Var2 = (gs5) viewT.getLayoutParams();
                    ss5 ss5VarE2 = RecyclerView.E(viewT);
                    boolean zG = ss5VarE2.g();
                    RecyclerView recyclerView2 = fs5Var.b;
                    if (zG) {
                        bm6 bm6Var2 = (bm6) recyclerView2.q.m;
                        ap7 ap7VarA2 = (ap7) bm6Var2.get(ss5VarE2);
                        if (ap7VarA2 == null) {
                            ap7VarA2 = ap7.a();
                            bm6Var2.put(ss5VarE2, ap7VarA2);
                        }
                        ap7VarA2.a = 1 | ap7VarA2.a;
                    } else {
                        recyclerView2.q.l(ss5VarE2);
                    }
                    fs5Var.a.q(viewT, i, gs5Var2, ss5VarE2.g());
                }
            } else {
                q84Var.p(view, i, false);
                gs5Var.c = true;
            }
        }
        if (gs5Var.d) {
            ss5VarE.a.invalidate();
            gs5Var.d = false;
        }
    }

    public abstract void a0(ls5 ls5Var, ps5 ps5Var);

    public void b(String str) {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.f(str);
        }
    }

    public void b0(ps5 ps5Var) {
        if (u() == 0) {
            return;
        }
        G(t(0));
    }

    public abstract boolean c();

    public void c0(Parcelable parcelable) {
    }

    public abstract boolean d();

    public Parcelable d0() {
        return null;
    }

    public boolean e(gs5 gs5Var) {
        return true;
    }

    public void e0(int i) {
    }

    public final void f0(ls5 ls5Var) {
        for (int iU = u() - 1; iU >= 0; iU--) {
            if (!RecyclerView.E(t(iU)).n()) {
                View viewT = t(iU);
                i0(iU);
                ls5Var.f(viewT);
            }
        }
    }

    public void g(int i, int i2, ps5 ps5Var, al0 al0Var) {
    }

    public final void g0(ls5 ls5Var) {
        ArrayList arrayList;
        int size = ls5Var.a.size();
        int i = size - 1;
        while (true) {
            arrayList = ls5Var.a;
            if (i < 0) {
                break;
            }
            View view = ((ss5) arrayList.get(i)).a;
            ss5 ss5VarE = RecyclerView.E(view);
            if (!ss5VarE.n()) {
                ss5VarE.m(false);
                if (ss5VarE.i()) {
                    this.b.removeDetachedView(view, false);
                }
                cs5 cs5Var = this.b.S;
                if (cs5Var != null) {
                    cs5Var.d(ss5VarE);
                }
                ss5VarE.m(true);
                ss5 ss5VarE2 = RecyclerView.E(view);
                ss5VarE2.m = null;
                ss5VarE2.n = false;
                ss5VarE2.i &= -33;
                ls5Var.g(ss5VarE2);
            }
            i--;
        }
        arrayList.clear();
        ArrayList arrayList2 = ls5Var.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.b.invalidate();
        }
    }

    public void h(int i, al0 al0Var) {
    }

    public final void h0(View view, ls5 ls5Var) {
        q84 q84Var = this.a;
        xr5 xr5Var = (xr5) q84Var.m;
        int iIndexOfChild = xr5Var.a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((pj0) q84Var.n).K(iIndexOfChild)) {
                q84Var.Q(view);
            }
            xr5Var.h(iIndexOfChild);
        }
        ls5Var.f(view);
    }

    public int i(ps5 ps5Var) {
        u();
        return 0;
    }

    public final void i0(int i) {
        if (t(i) != null) {
            q84 q84Var = this.a;
            int iA = q84Var.A(i);
            xr5 xr5Var = (xr5) q84Var.m;
            View childAt = xr5Var.a.getChildAt(iA);
            if (childAt == null) {
                return;
            }
            if (((pj0) q84Var.n).K(iA)) {
                q84Var.Q(childAt);
            }
            xr5Var.h(iA);
        }
    }

    public int j(ps5 ps5Var) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    public boolean j0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iD = D();
        int iF = F();
        int iE = this.m - E();
        int iC = this.n - C();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iD;
        int iMin = Math.min(0, i);
        int i2 = top - iF;
        int iMin2 = Math.min(0, i2);
        int i3 = iWidth - iE;
        int iMax = Math.max(0, i3);
        int iMax2 = Math.max(0, iHeight - iC);
        if (B() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i3);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i4 = iArr[0];
        int i5 = iArr[1];
        if (z2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iD2 = D();
                int iF2 = F();
                int iE2 = this.m - E();
                int iC2 = this.n - C();
                Rect rect2 = this.b.s;
                x(focusedChild, rect2);
                if (rect2.left - i4 < iE2 && rect2.right - i4 > iD2 && rect2.top - i5 < iC2 && rect2.bottom - i5 > iF2) {
                    if (i4 == 0) {
                    }
                    if (z) {
                        recyclerView.scrollBy(i4, i5);
                        return true;
                    }
                    recyclerView.U(i4, i5, false);
                    return true;
                }
            }
        } else if (i4 == 0 || i5 != 0) {
            if (z) {
                recyclerView.scrollBy(i4, i5);
                return true;
            }
            recyclerView.U(i4, i5, false);
            return true;
        }
        return false;
    }

    public int k(ps5 ps5Var) {
        return 0;
    }

    public final void k0() {
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public int l(ps5 ps5Var) {
        u();
        return 0;
    }

    public abstract int l0(int i, ls5 ls5Var, ps5 ps5Var);

    public int m(ps5 ps5Var) {
        return 0;
    }

    public abstract int m0(int i, ls5 ls5Var, ps5 ps5Var);

    public int n(ps5 ps5Var) {
        return 0;
    }

    public final void n0(RecyclerView recyclerView) {
        o0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public final void o(ls5 ls5Var) {
        for (int iU = u() - 1; iU >= 0; iU--) {
            View viewT = t(iU);
            ss5 ss5VarE = RecyclerView.E(viewT);
            if (!ss5VarE.n()) {
                if (!ss5VarE.e() || ss5VarE.g()) {
                    t(iU);
                    this.a.u(iU);
                    ls5Var.h(viewT);
                    this.b.q.l(ss5VarE);
                } else {
                    this.b.v.getClass();
                    i0(iU);
                    ls5Var.g(ss5VarE);
                }
            }
        }
    }

    public final void o0(int i, int i2) {
        this.m = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.k = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.C0;
        }
        this.n = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.l = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.C0;
        }
    }

    public View p(int i) {
        int iU = u();
        for (int i2 = 0; i2 < iU; i2++) {
            View viewT = t(i2);
            ss5 ss5VarE = RecyclerView.E(viewT);
            if (ss5VarE != null && ss5VarE.b() == i && !ss5VarE.n() && (this.b.m0.f || !ss5VarE.g())) {
                return viewT;
            }
        }
        return null;
    }

    public void p0(Rect rect, int i, int i2) {
        int iE = E() + D() + rect.width();
        int iC = C() + F() + rect.height();
        RecyclerView recyclerView = this.b;
        WeakHashMap weakHashMap = vo7.a;
        this.b.setMeasuredDimension(f(i, iE, recyclerView.getMinimumWidth()), f(i2, iC, this.b.getMinimumHeight()));
    }

    public gs5 q() {
        return new gs5(-2, -2);
    }

    public final void q0(int i, int i2) {
        int iU = u();
        if (iU == 0) {
            this.b.k(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < iU; i7++) {
            View viewT = t(i7);
            Rect rect = this.b.s;
            x(viewT, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.b.s.set(i6, i4, i3, i5);
        p0(this.b.s, i, i2);
    }

    public gs5 r(Context context, AttributeSet attributeSet) {
        return new gs5(context, attributeSet);
    }

    public final void r0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.b = null;
            this.a = null;
            this.m = 0;
            this.n = 0;
        } else {
            this.b = recyclerView;
            this.a = recyclerView.p;
            this.m = recyclerView.getWidth();
            this.n = recyclerView.getHeight();
        }
        this.k = 1073741824;
        this.l = 1073741824;
    }

    public gs5 s(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof gs5) {
            return new gs5((gs5) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new gs5((ViewGroup.MarginLayoutParams) layoutParams) : new gs5(layoutParams);
    }

    public final boolean s0(View view, int i, int i2, gs5 gs5Var) {
        return (!view.isLayoutRequested() && this.g && L(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) gs5Var).width) && L(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) gs5Var).height)) ? false : true;
    }

    public final View t(int i) {
        q84 q84Var = this.a;
        if (q84Var != null) {
            return q84Var.x(i);
        }
        return null;
    }

    public boolean t0() {
        return false;
    }

    public final int u() {
        q84 q84Var = this.a;
        if (q84Var != null) {
            return q84Var.y();
        }
        return 0;
    }

    public final boolean u0(View view, int i, int i2, gs5 gs5Var) {
        return (this.g && L(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) gs5Var).width) && L(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) gs5Var).height)) ? false : true;
    }

    public boolean v0() {
        return false;
    }

    public int w(ls5 ls5Var, ps5 ps5Var) {
        RecyclerView recyclerView = this.b;
        if (recyclerView == null || recyclerView.v == null || !c()) {
            return 1;
        }
        return this.b.v.a();
    }

    public void x(View view, Rect rect) {
        int[] iArr = RecyclerView.C0;
        gs5 gs5Var = (gs5) view.getLayoutParams();
        Rect rect2 = gs5Var.b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) gs5Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) gs5Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) gs5Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) gs5Var).bottomMargin);
    }
}
