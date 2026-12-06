package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import defpackage.al0;
import defpackage.ap7;
import defpackage.as5;
import defpackage.bm6;
import defpackage.bp7;
import defpackage.bs5;
import defpackage.cr4;
import defpackage.cs5;
import defpackage.ed0;
import defpackage.fs5;
import defpackage.gs5;
import defpackage.hs5;
import defpackage.hs6;
import defpackage.is5;
import defpackage.jh2;
import defpackage.js5;
import defpackage.ju3;
import defpackage.ks5;
import defpackage.l81;
import defpackage.ls5;
import defpackage.ms5;
import defpackage.n02;
import defpackage.no5;
import defpackage.ns5;
import defpackage.oo7;
import defpackage.or1;
import defpackage.os5;
import defpackage.p44;
import defpackage.pj0;
import defpackage.ps5;
import defpackage.q6;
import defpackage.q84;
import defpackage.qo7;
import defpackage.qs5;
import defpackage.rs5;
import defpackage.ss5;
import defpackage.ur4;
import defpackage.us5;
import defpackage.v9;
import defpackage.vo7;
import defpackage.wr5;
import defpackage.x02;
import defpackage.xd;
import defpackage.xn0;
import defpackage.xr5;
import defpackage.yr5;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.jsoup.internal.SharedConstants;
import org.schabi.newpipe.extractor.stream.Stream;
import org.schabi.newpipe.extractor.utils.ManifestCreatorCache;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup {
    public static final int[] C0 = {R.attr.nestedScrollingEnabled};
    public static final Class[] D0;
    public static final wr5 E0;
    public boolean A;
    public final xd A0;
    public boolean B;
    public final xr5 B0;
    public boolean C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int H;
    public final AccessibilityManager I;
    public boolean J;
    public boolean K;
    public int L;
    public int M;
    public bs5 N;
    public EdgeEffect O;
    public EdgeEffect P;
    public EdgeEffect Q;
    public EdgeEffect R;
    public cs5 S;
    public int T;
    public int U;
    public VelocityTracker V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public final int e0;
    public final int f0;
    public final float g0;
    public final float h0;
    public final ns5 i;
    public boolean i0;
    public final rs5 j0;
    public jh2 k0;
    public final al0 l0;
    public final ls5 m;
    public final ps5 m0;
    public os5 n;
    public is5 n0;
    public final xn0 o;
    public ArrayList o0;
    public final q84 p;
    public boolean p0;
    public final bp7 q;
    public boolean q0;
    public boolean r;
    public final xr5 r0;
    public final Rect s;
    public boolean s0;
    public final Rect t;
    public us5 t0;
    public final RectF u;
    public final int[] u0;
    public yr5 v;
    public ur4 v0;
    public fs5 w;
    public final int[] w0;
    public final ArrayList x;
    public final int[] x0;
    public final ArrayList y;
    public final int[] y0;
    public x02 z;
    public final ArrayList z0;

    static {
        Class cls = Integer.TYPE;
        D0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        E0 = new wr5();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        char c;
        int i;
        int i2;
        Constructor constructor;
        Object[] objArr;
        super(context, attributeSet, com.auditive.app.R.attr.recyclerViewStyle);
        this.i = new ns5(this);
        this.m = new ls5(this);
        this.q = new bp7((byte) 0);
        this.s = new Rect();
        this.t = new Rect();
        this.u = new RectF();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.D = 0;
        this.J = false;
        this.K = false;
        this.L = 0;
        this.M = 0;
        this.N = new bs5();
        l81 l81Var = new l81();
        l81Var.a = null;
        l81Var.b = new ArrayList();
        l81Var.c = (byte) 120;
        l81Var.d = (byte) 120;
        l81Var.e = (short) 250;
        l81Var.f = (short) 250;
        l81Var.g = true;
        l81Var.h = new ArrayList();
        l81Var.i = new ArrayList();
        l81Var.j = new ArrayList();
        l81Var.k = new ArrayList();
        l81Var.l = new ArrayList();
        l81Var.m = new ArrayList();
        l81Var.n = new ArrayList();
        l81Var.o = new ArrayList();
        l81Var.p = new ArrayList();
        l81Var.q = new ArrayList();
        l81Var.r = new ArrayList();
        this.S = l81Var;
        this.T = 0;
        this.U = -1;
        this.g0 = Float.MIN_VALUE;
        this.h0 = Float.MIN_VALUE;
        this.i0 = true;
        this.j0 = new rs5(this);
        this.l0 = new al0();
        ps5 ps5Var = new ps5();
        ps5Var.a = 0;
        ps5Var.b = 0;
        ps5Var.c = (byte) 1;
        ps5Var.d = 0;
        ps5Var.e = false;
        ps5Var.f = false;
        ps5Var.g = false;
        ps5Var.h = false;
        ps5Var.i = false;
        ps5Var.j = false;
        this.m0 = ps5Var;
        this.p0 = false;
        this.q0 = false;
        xr5 xr5Var = new xr5(this);
        this.r0 = xr5Var;
        this.s0 = false;
        this.u0 = new int[2];
        this.w0 = new int[2];
        this.x0 = new int[2];
        this.y0 = new int[2];
        this.z0 = new ArrayList();
        this.A0 = new xd((Object) this, (byte) 14);
        this.B0 = new xr5(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.d0 = viewConfiguration.getScaledTouchSlop();
        this.g0 = viewConfiguration.getScaledHorizontalScrollFactor();
        this.h0 = viewConfiguration.getScaledVerticalScrollFactor();
        this.e0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.S.a = xr5Var;
        xr5 xr5Var2 = new xr5(this);
        xn0 xn0Var = new xn0();
        xn0Var.m = new v9(30);
        xn0Var.i = new ArrayList();
        xn0Var.n = new ArrayList();
        xn0Var.o = xr5Var2;
        xn0Var.p = new p44((Object) xn0Var, (byte) 7);
        this.o = xn0Var;
        this.p = new q84(new xr5(this));
        WeakHashMap weakHashMap = vo7.a;
        if (qo7.a(this) == 0) {
            qo7.b(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.I = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new us5(this));
        int[] iArr = no5.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, com.auditive.app.R.attr.recyclerViewStyle, 0);
        saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, com.auditive.app.R.attr.recyclerViewStyle, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.r = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                ed0.j("Trying to set fast scroller without both required drawables.".concat(v()));
                throw null;
            }
            Resources resources = getContext().getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(com.auditive.app.R.dimen.fastscroll_default_thickness);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(com.auditive.app.R.dimen.fastscroll_minimum_range);
            int dimensionPixelOffset = resources.getDimensionPixelOffset(com.auditive.app.R.dimen.fastscroll_margin);
            c = 3;
            i = com.auditive.app.R.attr.recyclerViewStyle;
            i2 = 4;
            new x02(this, stateListDrawable, drawable, stateListDrawable2, drawable2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelOffset);
        } else {
            c = 3;
            i = com.auditive.app.R.attr.recyclerViewStyle;
            i2 = 4;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(fs5.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(D0);
                        objArr = new Object[i2];
                        objArr[0] = context;
                        objArr[r11] = attributeSet;
                        objArr[2] = Integer.valueOf(i);
                        objArr[c] = 0;
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                            objArr = null;
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((fs5) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    cr4.d(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", str, e3);
                    throw null;
                } catch (ClassNotFoundException e4) {
                    cr4.d(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", str, e4);
                    throw null;
                } catch (IllegalAccessException e5) {
                    cr4.d(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", str, e5);
                    throw null;
                } catch (InstantiationException e6) {
                    cr4.d(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e6);
                    throw null;
                } catch (InvocationTargetException e7) {
                    cr4.d(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", str, e7);
                    throw null;
                }
            }
        }
        int[] iArr2 = C0;
        int i3 = i;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i3, 0);
        boolean z = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z);
    }

    public static RecyclerView A(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewA = A(viewGroup.getChildAt(i));
            if (recyclerViewA != null) {
                return recyclerViewA;
            }
        }
        return null;
    }

    public static ss5 E(View view) {
        if (view == null) {
            return null;
        }
        return ((gs5) view.getLayoutParams()).a;
    }

    public static void g(ss5 ss5Var) {
        WeakReference weakReference = ss5Var.b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == ss5Var.a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            ss5Var.b = null;
        }
    }

    private ur4 getScrollingChildHelper() {
        ur4 ur4Var = this.v0;
        if (ur4Var != null) {
            return ur4Var;
        }
        ur4 ur4Var2 = new ur4(this);
        this.v0 = ur4Var2;
        return ur4Var2;
    }

    public final ss5 B(int i) {
        ss5 ss5Var = null;
        if (this.J) {
            return null;
        }
        q84 q84Var = this.p;
        int iC = q84Var.C();
        for (int i2 = 0; i2 < iC; i2++) {
            ss5 ss5VarE = E(q84Var.B(i2));
            if (ss5VarE != null && !ss5VarE.g() && C(ss5VarE) == i) {
                if (!((ArrayList) q84Var.o).contains(ss5VarE.a)) {
                    return ss5VarE;
                }
                ss5Var = ss5VarE;
            }
        }
        return ss5Var;
    }

    public final int C(ss5 ss5Var) {
        if ((ss5Var.i & 524) == 0 && ss5Var.d()) {
            int i = ss5Var.c;
            ArrayList arrayList = (ArrayList) this.o.i;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                q6 q6Var = (q6) arrayList.get(i2);
                byte b = q6Var.a;
                if (b != 1) {
                    if (b == 2) {
                        int i3 = q6Var.b;
                        if (i3 <= i) {
                            int i4 = q6Var.c;
                            if (i3 + i4 <= i) {
                                i -= i4;
                            }
                        } else {
                            continue;
                        }
                    } else if (b == 8) {
                        int i5 = q6Var.b;
                        if (i5 == i) {
                            i = q6Var.c;
                        } else {
                            if (i5 < i) {
                                i--;
                            }
                            if (q6Var.c <= i) {
                                i++;
                            }
                        }
                    }
                } else if (q6Var.b <= i) {
                    i += q6Var.c;
                }
            }
            return i;
        }
        return -1;
    }

    public final ss5 D(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return E(view);
        }
        hs6.j("View ", view, " is not a direct child of ", this);
        return null;
    }

    public final Rect F(View view) {
        gs5 gs5Var = (gs5) view.getLayoutParams();
        boolean z = gs5Var.c;
        Rect rect = gs5Var.b;
        if (!z || (this.m0.f && (gs5Var.a.j() || gs5Var.a.e()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Rect rect2 = this.s;
            rect2.set(0, 0, 0, 0);
            ((x02) arrayList.get(i)).getClass();
            ((gs5) view.getLayoutParams()).a.getClass();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        gs5Var.c = false;
        return rect;
    }

    public final boolean G() {
        return !this.C || this.J || this.o.z();
    }

    public final boolean H() {
        return this.L > 0;
    }

    public final void I() {
        q84 q84Var = this.p;
        int iC = q84Var.C();
        for (int i = 0; i < iC; i++) {
            ((gs5) q84Var.B(i).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.m.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            gs5 gs5Var = (gs5) ((ss5) arrayList.get(i2)).a.getLayoutParams();
            if (gs5Var != null) {
                gs5Var.c = true;
            }
        }
    }

    public final void J(int i, int i2, boolean z) {
        int i3 = i + i2;
        q84 q84Var = this.p;
        int iC = q84Var.C();
        for (int i4 = 0; i4 < iC; i4++) {
            ss5 ss5VarE = E(q84Var.B(i4));
            if (ss5VarE != null && !ss5VarE.n()) {
                int i5 = ss5VarE.c;
                ps5 ps5Var = this.m0;
                if (i5 >= i3) {
                    ss5VarE.k(-i2, z);
                    ps5Var.e = true;
                } else if (i5 >= i) {
                    ss5VarE.a(8);
                    ss5VarE.k(-i2, z);
                    ss5VarE.c = i - 1;
                    ps5Var.e = true;
                }
            }
        }
        ls5 ls5Var = this.m;
        ArrayList arrayList = ls5Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ss5 ss5Var = (ss5) arrayList.get(size);
            if (ss5Var != null) {
                int i6 = ss5Var.c;
                if (i6 >= i3) {
                    ss5Var.k(-i2, z);
                } else if (i6 >= i) {
                    ss5Var.a(8);
                    ls5Var.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void K() {
        this.L++;
    }

    public final void L(boolean z) {
        int i;
        AccessibilityManager accessibilityManager;
        int i2 = this.L - 1;
        this.L = i2;
        if (i2 < 1) {
            this.L = 0;
            if (z) {
                int i3 = this.H;
                this.H = 0;
                if (i3 != 0 && (accessibilityManager = this.I) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.z0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ss5 ss5Var = (ss5) arrayList.get(size);
                    if (ss5Var.a.getParent() == this && !ss5Var.n() && (i = ss5Var.p) != -1) {
                        View view = ss5Var.a;
                        WeakHashMap weakHashMap = vo7.a;
                        view.setImportantForAccessibility(i);
                        ss5Var.p = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void M(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.U) {
            int i = actionIndex == 0 ? 1 : 0;
            this.U = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.b0 = x;
            this.W = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.c0 = y;
            this.a0 = y;
        }
    }

    public final void N() {
        if (this.s0 || !this.A) {
            return;
        }
        WeakHashMap weakHashMap = vo7.a;
        postOnAnimation(this.A0);
        this.s0 = true;
    }

    public final void O(boolean z) {
        this.K = z | this.K;
        this.J = true;
        q84 q84Var = this.p;
        int iC = q84Var.C();
        for (int i = 0; i < iC; i++) {
            ss5 ss5VarE = E(q84Var.B(i));
            if (ss5VarE != null && !ss5VarE.n()) {
                ss5VarE.a(6);
            }
        }
        I();
        ls5 ls5Var = this.m;
        ArrayList arrayList = ls5Var.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ss5 ss5Var = (ss5) arrayList.get(i2);
            if (ss5Var != null) {
                ss5Var.a(6);
                ss5Var.a(1024);
            }
        }
        ls5Var.d();
    }

    public final void P(ss5 ss5Var, n02 n02Var) {
        ss5Var.i &= -8193;
        boolean z = this.m0.g;
        bp7 bp7Var = this.q;
        if (z && ss5Var.j() && !ss5Var.g() && !ss5Var.n()) {
            this.v.getClass();
            ((ju3) bp7Var.n).d(ss5Var.c, ss5Var);
        }
        bm6 bm6Var = (bm6) bp7Var.m;
        ap7 ap7VarA = (ap7) bm6Var.get(ss5Var);
        if (ap7VarA == null) {
            ap7VarA = ap7.a();
            bm6Var.put(ss5Var, ap7VarA);
        }
        ap7VarA.b = n02Var;
        ap7VarA.a |= 4;
    }

    public final void Q(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.s;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof gs5) {
            gs5 gs5Var = (gs5) layoutParams;
            if (!gs5Var.c) {
                Rect rect2 = gs5Var.b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.w.j0(this, view, this.s, !this.C, view2 == null);
    }

    public final void R() {
        VelocityTracker velocityTracker = this.V;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        X(0);
        EdgeEffect edgeEffect = this.O;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.O.isFinished();
        }
        EdgeEffect edgeEffect2 = this.P;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        EdgeEffect edgeEffect3 = this.Q;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        EdgeEffect edgeEffect4 = this.R;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.R.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = vo7.a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb A[DONT_INVERT, PHI: r7
      0x00fb: PHI (r7v10 boolean) = (r7v8 boolean), (r7v11 boolean) binds: [B:34:0x00e2, B:32:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    public final boolean S(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        j();
        yr5 yr5Var = this.v;
        int[] iArr = this.y0;
        if (yr5Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            T(iArr, i, i2);
            i3 = iArr[0];
            i4 = iArr[1];
            i5 = i - i3;
            i6 = i2 - i4;
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if (!this.x.isEmpty()) {
            invalidate();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        p(i3, i4, i5, i6, this.w0, 0, iArr);
        int i7 = iArr[0];
        int i8 = i5 - i7;
        int i9 = iArr[1];
        int i10 = i6 - i9;
        boolean z3 = (i7 == 0 && i9 == 0) ? false : true;
        int i11 = this.b0;
        int[] iArr2 = this.w0;
        int i12 = iArr2[0];
        this.b0 = i11 - i12;
        int i13 = this.c0;
        int i14 = iArr2[1];
        this.c0 = i13 - i14;
        int[] iArr3 = this.x0;
        iArr3[0] = iArr3[0] + i12;
        iArr3[1] = iArr3[1] + i14;
        if (getOverScrollMode() != 2) {
            if (motionEvent == null || (motionEvent.getSource() & 8194) == 8194) {
                z = true;
            } else {
                float x = motionEvent.getX();
                float f = i8;
                float y = motionEvent.getY();
                float f2 = i10;
                if (f < 0.0f) {
                    s();
                    z = true;
                    or1.a(this.O, (-f) / getWidth(), 1.0f - (y / getHeight()));
                } else {
                    z = true;
                    if (f > 0.0f) {
                        t();
                        or1.a(this.Q, f / getWidth(), y / getHeight());
                    } else {
                        z2 = false;
                    }
                    if (f2 < 0.0f) {
                        u();
                        or1.a(this.P, (-f2) / getHeight(), x / getWidth());
                    } else if (f2 > 0.0f) {
                        r();
                        or1.a(this.R, f2 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z2 || f != 0.0f || f2 != 0.0f) {
                        WeakHashMap weakHashMap = vo7.a;
                        postInvalidateOnAnimation();
                    }
                    z2 = z;
                    if (z2) {
                        WeakHashMap weakHashMap2 = vo7.a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = vo7.a;
                        postInvalidateOnAnimation();
                    }
                }
                z2 = z;
                if (f2 < 0.0f) {
                    u();
                    or1.a(this.P, (-f2) / getHeight(), x / getWidth());
                } else if (f2 > 0.0f) {
                    r();
                    or1.a(this.R, f2 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z2) {
                    WeakHashMap weakHashMap4 = vo7.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = vo7.a;
                    postInvalidateOnAnimation();
                }
                z2 = z;
                if (z2) {
                    WeakHashMap weakHashMap6 = vo7.a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = vo7.a;
                    postInvalidateOnAnimation();
                }
            }
            i(i, i2);
        } else {
            z = true;
        }
        if (i3 != 0 || i4 != 0) {
            q(i3, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (!z3 && i3 == 0 && i4 == 0) {
            return false;
        }
        return z;
    }

    public final void T(int[] iArr, int i, int i2) {
        ss5 ss5Var;
        V();
        K();
        Trace.beginSection("RV Scroll");
        ps5 ps5Var = this.m0;
        w(ps5Var);
        ls5 ls5Var = this.m;
        int iL0 = i != 0 ? this.w.l0(i, ls5Var, ps5Var) : 0;
        int iM0 = i2 != 0 ? this.w.m0(i2, ls5Var, ps5Var) : 0;
        Trace.endSection();
        q84 q84Var = this.p;
        int iY = q84Var.y();
        for (int i3 = 0; i3 < iY; i3++) {
            View viewX = q84Var.x(i3);
            ss5 ss5VarD = D(viewX);
            if (ss5VarD != null && (ss5Var = ss5VarD.h) != null) {
                View view = ss5Var.a;
                int left = viewX.getLeft();
                int top = viewX.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        L(true);
        W(false);
        if (iArr != null) {
            iArr[0] = iL0;
            iArr[1] = iM0;
        }
    }

    public final void U(int i, int i2, boolean z) {
        int iRound;
        fs5 fs5Var = this.w;
        if (fs5Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.F) {
            return;
        }
        int i3 = !fs5Var.c() ? 0 : i;
        int i4 = !this.w.d() ? 0 : i2;
        if (i3 == 0 && i4 == 0) {
            return;
        }
        if (z) {
            int i5 = i3 != 0 ? 1 : 0;
            if (i4 != 0) {
                i5 |= 2;
            }
            getScrollingChildHelper().g(i5, 1);
        }
        rs5 rs5Var = this.j0;
        RecyclerView recyclerView = rs5Var.r;
        int iAbs = Math.abs(i3);
        int iAbs2 = Math.abs(i4);
        boolean z2 = iAbs > iAbs2;
        int iSqrt = (int) Math.sqrt(0.0d);
        int iSqrt2 = (int) Math.sqrt((i4 * i4) + (i3 * i3));
        int width = z2 ? recyclerView.getWidth() : recyclerView.getHeight();
        int i6 = width / 2;
        float f = width;
        float f2 = i6;
        float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
        if (iSqrt > 0) {
            iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
        } else {
            if (!z2) {
                iAbs = iAbs2;
            }
            iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
        }
        int iMin = Math.min(iRound, 2000);
        Interpolator interpolator = rs5Var.o;
        wr5 wr5Var = E0;
        if (interpolator != wr5Var) {
            rs5Var.o = wr5Var;
            rs5Var.n = new OverScroller(recyclerView.getContext(), wr5Var);
        }
        rs5Var.m = 0;
        rs5Var.i = 0;
        recyclerView.setScrollState(2);
        rs5Var.n.startScroll(0, 0, i3, i4, iMin);
        if (rs5Var.p) {
            rs5Var.q = true;
            return;
        }
        RecyclerView recyclerView2 = rs5Var.r;
        recyclerView2.removeCallbacks(rs5Var);
        WeakHashMap weakHashMap = vo7.a;
        recyclerView2.postOnAnimation(rs5Var);
    }

    public final void V() {
        int i = this.D + 1;
        this.D = i;
        if (i != 1 || this.F) {
            return;
        }
        this.E = false;
    }

    public final void W(boolean z) {
        int i = this.D;
        if (i < 1) {
            this.D = 1;
            i = 1;
        }
        if (!z && !this.F) {
            this.E = false;
        }
        if (i == 1) {
            if (z && this.E && !this.F && this.w != null && this.v != null) {
                l();
            }
            if (!this.F) {
                this.E = false;
            }
        }
        this.D--;
    }

    public final void X(int i) {
        getScrollingChildHelper().h(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            fs5Var.getClass();
        }
        super.addFocusables(arrayList, i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof gs5) && this.w.e((gs5) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        fs5 fs5Var = this.w;
        if (fs5Var != null && fs5Var.c()) {
            return this.w.i(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        fs5 fs5Var = this.w;
        if (fs5Var != null && fs5Var.c()) {
            return this.w.j(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        fs5 fs5Var = this.w;
        if (fs5Var != null && fs5Var.c()) {
            return this.w.k(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        fs5 fs5Var = this.w;
        if (fs5Var != null && fs5Var.d()) {
            return this.w.l(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        fs5 fs5Var = this.w;
        if (fs5Var != null && fs5Var.d()) {
            return this.w.m(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        fs5 fs5Var = this.w;
        if (fs5Var != null && fs5Var.d()) {
            return this.w.n(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().d(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            x02 x02Var = (x02) arrayList.get(i);
            if (x02Var.q != x02Var.s.getWidth() || x02Var.r != x02Var.s.getHeight()) {
                x02Var.q = x02Var.s.getWidth();
                x02Var.r = x02Var.s.getHeight();
                x02Var.d(0);
            } else if (x02Var.A != 0) {
                if (x02Var.t) {
                    int i2 = x02Var.q;
                    int i3 = x02Var.e;
                    int i4 = i2 - i3;
                    int i5 = x02Var.l;
                    int i6 = x02Var.k;
                    int i7 = i5 - (i6 / 2);
                    StateListDrawable stateListDrawable = x02Var.c;
                    stateListDrawable.setBounds(0, 0, i3, i6);
                    Drawable drawable = x02Var.d;
                    drawable.setBounds(0, 0, x02Var.f, x02Var.r);
                    RecyclerView recyclerView = x02Var.s;
                    WeakHashMap weakHashMap = vo7.a;
                    if (recyclerView.getLayoutDirection() == 1) {
                        drawable.draw(canvas);
                        canvas.translate(i3, i7);
                        canvas.scale(-1.0f, 1.0f);
                        stateListDrawable.draw(canvas);
                        canvas.scale(1.0f, 1.0f);
                        canvas.translate(-i3, -i7);
                    } else {
                        canvas.translate(i4, 0.0f);
                        drawable.draw(canvas);
                        canvas.translate(0.0f, i7);
                        stateListDrawable.draw(canvas);
                        canvas.translate(-i4, -i7);
                    }
                }
                if (x02Var.u) {
                    int i8 = x02Var.r;
                    int i9 = x02Var.i;
                    int i10 = i8 - i9;
                    int i11 = x02Var.o;
                    int i12 = x02Var.n;
                    int i13 = i11 - (i12 / 2);
                    StateListDrawable stateListDrawable2 = x02Var.g;
                    stateListDrawable2.setBounds(0, 0, i12, i9);
                    Drawable drawable2 = x02Var.h;
                    drawable2.setBounds(0, 0, x02Var.q, x02Var.j);
                    canvas.translate(0.0f, i10);
                    drawable2.draw(canvas);
                    canvas.translate(i13, 0.0f);
                    stateListDrawable2.draw(canvas);
                    canvas.translate(-i13, -i10);
                }
            }
            i++;
        }
        EdgeEffect edgeEffect = this.O;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.r ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.O;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.P;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.r) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.P;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.Q;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.r ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.Q;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.R;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.r) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.R;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.S == null || arrayList.size() <= 0 || !this.S.f()) ? z : true) {
            WeakHashMap weakHashMap2 = vo7.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(ss5 ss5Var) {
        View view = ss5Var.a;
        boolean z = view.getParent() == this;
        this.m.j(D(view));
        boolean zI = ss5Var.i();
        q84 q84Var = this.p;
        if (zI) {
            q84Var.q(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z) {
            q84Var.p(view, -1, true);
            return;
        }
        int iIndexOfChild = ((xr5) q84Var.m).a.indexOfChild(view);
        if (iIndexOfChild < 0) {
            cr4.n(view, "view is not a child, cannot hide ");
        } else {
            ((pj0) q84Var.n).M(iIndexOfChild);
            q84Var.D(view);
        }
    }

    public final void f(String str) {
        if (!H()) {
            if (this.M > 0) {
                Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(v()));
            }
        } else if (str == null) {
            ed0.l("Cannot call this method while RecyclerView is computing a layout or scrolling".concat(v()));
        } else {
            ed0.l(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x014f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0157  */
    /* JADX WARN: Code duplicated, block: B:114:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x015e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0179 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0182  */
    /* JADX WARN: Code duplicated, block: B:125:0x0184  */
    /* JADX WARN: Code duplicated, block: B:126:0x0186  */
    /* JADX WARN: Code duplicated, block: B:129:0x018a  */
    /* JADX WARN: Code duplicated, block: B:130:0x018c  */
    /* JADX WARN: Code duplicated, block: B:131:0x018e  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:79:0x010d  */
    /* JADX WARN: Code duplicated, block: B:80:0x010f  */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x015b, code lost:
    
        if (r16 > 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0179, code lost:
    
        if (r5 > 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x017c, code lost:
    
        if (r16 < 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x017f, code lost:
    
        if (r5 < 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0187, code lost:
    
        if ((r5 * r6) < 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x018f, code lost:
    
        if ((r5 * r6) > 0) goto L134;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x015e, please report this as an issue */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View focusSearch(android.view.View r18, int r19) {
        /*
            Method dump skipped, instruction units count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            return fs5Var.q();
        }
        ed0.l("RecyclerView has no LayoutManager".concat(v()));
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            return fs5Var.r(getContext(), attributeSet);
        }
        ed0.l("RecyclerView has no LayoutManager".concat(v()));
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public yr5 getAdapter() {
        return this.v;
    }

    @Override // android.view.View
    public int getBaseline() {
        fs5 fs5Var = this.w;
        if (fs5Var == null) {
            return super.getBaseline();
        }
        fs5Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return super.getChildDrawingOrder(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.r;
    }

    public us5 getCompatAccessibilityDelegate() {
        return this.t0;
    }

    public bs5 getEdgeEffectFactory() {
        return this.N;
    }

    public cs5 getItemAnimator() {
        return this.S;
    }

    public int getItemDecorationCount() {
        return this.x.size();
    }

    public fs5 getLayoutManager() {
        return this.w;
    }

    public int getMaxFlingVelocity() {
        return this.f0;
    }

    public int getMinFlingVelocity() {
        return this.e0;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public hs5 getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.i0;
    }

    public ks5 getRecycledViewPool() {
        return this.m.c();
    }

    public int getScrollState() {
        return this.T;
    }

    public final void h() {
        q84 q84Var = this.p;
        int iC = q84Var.C();
        for (int i = 0; i < iC; i++) {
            ss5 ss5VarE = E(q84Var.B(i));
            if (!ss5VarE.n()) {
                ss5VarE.d = -1;
                ss5VarE.f = -1;
            }
        }
        ls5 ls5Var = this.m;
        ArrayList arrayList = ls5Var.a;
        ArrayList arrayList2 = ls5Var.c;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            ss5 ss5Var = (ss5) arrayList2.get(i2);
            ss5Var.d = -1;
            ss5Var.f = -1;
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ss5 ss5Var2 = (ss5) arrayList.get(i3);
            ss5Var2.d = -1;
            ss5Var2.f = -1;
        }
        ArrayList arrayList3 = ls5Var.b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i4 = 0; i4 < size3; i4++) {
                ss5 ss5Var3 = (ss5) ls5Var.b.get(i4);
                ss5Var3.d = -1;
                ss5Var3.f = -1;
            }
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.O;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.O.onRelease();
            zIsFinished = this.O.isFinished();
        }
        EdgeEffect edgeEffect2 = this.Q;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.Q.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        EdgeEffect edgeEffect3 = this.P;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.P.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        EdgeEffect edgeEffect4 = this.R;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.R.onRelease();
            zIsFinished |= this.R.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = vo7.a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.A;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.F;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j() {
        if (!this.C || this.J) {
            Trace.beginSection("RV FullInvalidate");
            l();
            Trace.endSection();
        } else if (this.o.z()) {
            this.o.getClass();
            if (this.o.z()) {
                Trace.beginSection("RV FullInvalidate");
                l();
                Trace.endSection();
            }
        }
    }

    public final void k(int i, int i2) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = vo7.a;
        setMeasuredDimension(fs5.f(i, paddingRight, getMinimumWidth()), fs5.f(i2, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0250  */
    /* JADX WARN: Code duplicated, block: B:148:0x031e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0324  */
    /* JADX WARN: Code duplicated, block: B:153:0x032f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0334  */
    /* JADX WARN: Code duplicated, block: B:159:0x033c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0343  */
    /* JADX WARN: Code duplicated, block: B:165:0x034d A[LOOP:3: B:158:0x033a->B:165:0x034d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:168:0x035a  */
    /* JADX WARN: Code duplicated, block: B:171:0x0361  */
    /* JADX WARN: Code duplicated, block: B:174:0x036b A[LOOP:4: B:167:0x0358->B:174:0x036b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x0370  */
    /* JADX WARN: Code duplicated, block: B:200:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x036e A[EDGE_INSN: B:204:0x036e->B:175:0x036e BREAK  A[LOOP:4: B:167:0x0358->B:174:0x036b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0369 A[SYNTHETIC] */
    public final void l() {
        boolean z;
        int i;
        View viewFindViewById;
        int i2;
        int iB;
        int i3;
        int iMin;
        ss5 ss5VarB;
        View view;
        ss5 ss5VarB2;
        View view2;
        bm6 bm6Var;
        n02 n02Var;
        int i4;
        boolean zG;
        boolean z2;
        if (this.v == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.w == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        ps5 ps5Var = this.m0;
        boolean z3 = false;
        ps5Var.h = false;
        boolean z4 = true;
        if (ps5Var.c == 1) {
            m();
            this.w.n0(this);
            n();
        } else {
            xn0 xn0Var = this.o;
            if ((((ArrayList) xn0Var.n).isEmpty() || ((ArrayList) xn0Var.i).isEmpty()) && this.w.m == getWidth() && this.w.n == getHeight()) {
                this.w.n0(this);
            } else {
                this.w.n0(this);
                n();
            }
        }
        int i5 = 4;
        ps5Var.a(4);
        V();
        K();
        ps5Var.c = (byte) 1;
        boolean z5 = ps5Var.i;
        q84 q84Var = this.p;
        ls5 ls5Var = this.m;
        bp7 bp7Var = this.q;
        if (z5) {
            int iY = q84Var.y() - 1;
            while (iY >= 0) {
                ss5 ss5VarE = E(q84Var.x(iY));
                if (ss5VarE.n()) {
                    z2 = z4;
                } else {
                    this.v.getClass();
                    long j = ss5VarE.c;
                    this.S.getClass();
                    n02 n02Var2 = new n02((byte) 5);
                    n02Var2.b(ss5VarE);
                    ju3 ju3Var = (ju3) bp7Var.n;
                    z2 = z4;
                    bm6 bm6Var2 = (bm6) bp7Var.m;
                    ss5 ss5Var = (ss5) ju3Var.b(j);
                    if (ss5Var == null || ss5Var.n()) {
                        bp7Var.h(ss5VarE, n02Var2);
                    } else {
                        ap7 ap7Var = (ap7) bm6Var2.get(ss5Var);
                        boolean z6 = (ap7Var == null || (ap7Var.a & 1) == 0) ? z3 : z2;
                        ap7 ap7Var2 = (ap7) bm6Var2.get(ss5VarE);
                        boolean z7 = (ap7Var2 == null || (ap7Var2.a & 1) == 0) ? z3 : z2;
                        if (z6 && ss5Var == ss5VarE) {
                            bp7Var.h(ss5VarE, n02Var2);
                        } else {
                            n02 n02VarK = bp7Var.k(ss5Var, i5);
                            bp7Var.h(ss5VarE, n02Var2);
                            n02 n02VarK2 = bp7Var.k(ss5VarE, 8);
                            if (n02VarK == null) {
                                int iY2 = q84Var.y();
                                for (int i6 = 0; i6 < iY2; i6++) {
                                    ss5 ss5VarE2 = E(q84Var.x(i6));
                                    if (ss5VarE2 != ss5VarE) {
                                        this.v.getClass();
                                        if (ss5VarE2.c == j) {
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + ss5VarE2 + " \n View Holder 2:" + ss5VarE + v());
                                        }
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + ss5Var + " cannot be found but it is necessary for " + ss5VarE + v());
                            } else {
                                ss5Var.m(false);
                                if (z6) {
                                    e(ss5Var);
                                }
                                if (ss5Var != ss5VarE) {
                                    if (z7) {
                                        e(ss5VarE);
                                    }
                                    ss5Var.g = ss5VarE;
                                    e(ss5Var);
                                    ls5Var.j(ss5Var);
                                    ss5VarE.m(false);
                                    ss5VarE.h = ss5Var;
                                }
                                if (this.S.a(ss5Var, ss5VarE, n02VarK, n02VarK2)) {
                                    N();
                                }
                            }
                        }
                    }
                }
                iY--;
                z4 = z2;
                z3 = false;
                i5 = 4;
            }
            z = z4;
            bm6 bm6Var3 = (bm6) bp7Var.m;
            int i7 = bm6Var3.n - 1;
            while (i7 >= 0) {
                ss5 ss5Var2 = (ss5) bm6Var3.e(i7);
                ap7 ap7Var3 = (ap7) bm6Var3.f(i7);
                int i8 = ap7Var3.a;
                int i9 = i8 & 3;
                xr5 xr5Var = this.B0;
                if (i9 == 3) {
                    RecyclerView recyclerView = xr5Var.a;
                    recyclerView.w.h0(ss5Var2.a, recyclerView.m);
                } else if ((i8 & 1) != 0) {
                    n02 n02Var3 = ap7Var3.b;
                    if (n02Var3 == null) {
                        RecyclerView recyclerView2 = xr5Var.a;
                        recyclerView2.w.h0(ss5Var2.a, recyclerView2.m);
                    } else {
                        xr5Var.g(ss5Var2, n02Var3, ap7Var3.c);
                    }
                } else if ((i8 & 14) == 14) {
                    xr5Var.f(ss5Var2, ap7Var3.b, ap7Var3.c);
                } else {
                    if ((i8 & 12) == 12) {
                        n02 n02Var4 = ap7Var3.b;
                        n02 n02Var5 = ap7Var3.c;
                        xr5Var.getClass();
                        ss5Var2.m(false);
                        RecyclerView recyclerView3 = xr5Var.a;
                        boolean z8 = recyclerView3.J;
                        cs5 cs5Var = recyclerView3.S;
                        if (!z8) {
                            l81 l81Var = (l81) cs5Var;
                            l81Var.getClass();
                            int i10 = n02Var4.b;
                            int i11 = n02Var5.b;
                            if (i10 == i11) {
                                bm6Var = bm6Var3;
                                if (n02Var4.c == n02Var5.c) {
                                    l81Var.c(ss5Var2);
                                    zG = false;
                                }
                                if (zG) {
                                    recyclerView3.N();
                                }
                            } else {
                                bm6Var = bm6Var3;
                            }
                            zG = l81Var.g(ss5Var2, i10, n02Var4.c, i11, n02Var5.c);
                            if (zG) {
                                recyclerView3.N();
                            }
                        } else if (cs5Var.a(ss5Var2, ss5Var2, n02Var4, n02Var5)) {
                            recyclerView3.N();
                        }
                        i4 = 0;
                        n02Var = null;
                    } else {
                        bm6Var = bm6Var3;
                        if ((i8 & 4) != 0) {
                            n02Var = null;
                            xr5Var.g(ss5Var2, ap7Var3.b, null);
                        } else {
                            n02Var = null;
                            if ((i8 & 8) != 0) {
                                xr5Var.f(ss5Var2, ap7Var3.b, ap7Var3.c);
                            }
                        }
                        i4 = 0;
                    }
                    ap7Var3.a = i4;
                    ap7Var3.b = n02Var;
                    ap7Var3.c = n02Var;
                    ap7.d.o(ap7Var3);
                    i7--;
                    bm6Var3 = bm6Var;
                }
                bm6Var = bm6Var3;
                i4 = 0;
                n02Var = null;
                ap7Var3.a = i4;
                ap7Var3.b = n02Var;
                ap7Var3.c = n02Var;
                ap7.d.o(ap7Var3);
                i7--;
                bm6Var3 = bm6Var;
            }
        } else {
            z = true;
        }
        View view3 = null;
        this.w.g0(ls5Var);
        ps5Var.a = ps5Var.d;
        this.J = false;
        this.K = false;
        ps5Var.i = false;
        ps5Var.j = false;
        this.w.e = false;
        ArrayList arrayList = ls5Var.b;
        if (arrayList != null) {
            arrayList.clear();
        }
        fs5 fs5Var = this.w;
        if (fs5Var.j) {
            fs5Var.i = 0;
            fs5Var.j = false;
            ls5Var.k();
        }
        this.w.b0(ps5Var);
        boolean z9 = z;
        L(z9);
        W(false);
        ((bm6) bp7Var.m).clear();
        ((ju3) bp7Var.n).a();
        int[] iArr = this.u0;
        int i12 = iArr[0];
        int i13 = iArr[z9 ? 1 : 0];
        z(iArr);
        if (iArr[0] != i12 || iArr[z9 ? 1 : 0] != i13) {
            q(0, 0);
        }
        if (this.i0 && this.v != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (ps5Var.l != -1) {
                    this.v.getClass();
                }
                if (q84Var.y() > 0) {
                    i2 = ps5Var.k;
                    if (i2 == -1) {
                        i2 = 0;
                    }
                    iB = ps5Var.b();
                    i3 = i2;
                    while (true) {
                        if (i3 >= iB) {
                            ss5VarB2 = B(i3);
                            if (ss5VarB2 == null) {
                                view2 = ss5VarB2.a;
                                if (view2.hasFocusable()) {
                                    view3 = view2;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        for (iMin = Math.min(iB, i2) - 1; iMin >= 0; iMin--) {
                            ss5VarB = B(iMin);
                            if (ss5VarB == null) {
                                break;
                                break;
                            }
                            view = ss5VarB.a;
                            if (view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                        }
                    }
                }
                if (view3 != null) {
                    i = ps5Var.m;
                    if (i != -1) {
                        view3 = viewFindViewById;
                    }
                    view3.requestFocus();
                }
            } else if (((ArrayList) q84Var.o).contains(getFocusedChild())) {
                if (ps5Var.l != -1) {
                    this.v.getClass();
                }
                if (q84Var.y() > 0) {
                    i2 = ps5Var.k;
                    if (i2 == -1) {
                        i2 = 0;
                    }
                    iB = ps5Var.b();
                    i3 = i2;
                    while (true) {
                        if (i3 >= iB) {
                            ss5VarB2 = B(i3);
                            if (ss5VarB2 == null) {
                                view2 = ss5VarB2.a;
                                if (view2.hasFocusable()) {
                                    view3 = view2;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            ss5VarB = B(iMin);
                            if (ss5VarB == null) {
                                break;
                            }
                            view = ss5VarB.a;
                            if (view.hasFocusable()) {
                                view3 = view;
                                break;
                            }
                        }
                    }
                }
                if (view3 != null) {
                    i = ps5Var.m;
                    if (i != -1 && (viewFindViewById = view3.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                        view3 = viewFindViewById;
                    }
                    view3.requestFocus();
                }
            }
        }
        ps5Var.l = -1L;
        ps5Var.k = -1;
        ps5Var.m = -1;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:104:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:115:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:118:0x0204  */
    /* JADX WARN: Code duplicated, block: B:119:0x0208  */
    /* JADX WARN: Code duplicated, block: B:121:0x020d  */
    /* JADX WARN: Code duplicated, block: B:251:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:345:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0191  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x019e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bc  */
    public final void m() {
        ju3 ju3Var;
        bm6 bm6Var;
        boolean z;
        View viewX;
        int iC;
        ap7 ap7Var;
        ju3 ju3Var2;
        bm6 bm6Var2;
        boolean z2;
        boolean z3;
        byte b;
        boolean z4;
        boolean z5;
        q6 q6VarF;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        q6 q6VarF2;
        int i9;
        int i10;
        int i11;
        q6 q6VarF3;
        ps5 ps5Var = this.m0;
        byte b2 = 1;
        ps5Var.a(1);
        w(ps5Var);
        byte b3 = 0;
        ps5Var.h = false;
        V();
        bp7 bp7Var = this.q;
        bm6 bm6Var3 = (bm6) bp7Var.m;
        bm6 bm6Var4 = (bm6) bp7Var.m;
        bm6Var3.clear();
        ju3 ju3Var3 = (ju3) bp7Var.n;
        ju3Var3.a();
        K();
        boolean z6 = this.J;
        xn0 xn0Var = this.o;
        if (z6) {
            xn0Var.H((ArrayList) xn0Var.i);
            xn0Var.H((ArrayList) xn0Var.n);
            if (this.K) {
                this.w.W();
            }
        }
        int i12 = -1;
        if (this.S != null && this.w.v0()) {
            v9 v9Var = (v9) xn0Var.m;
            xr5 xr5Var = (xr5) xn0Var.o;
            p44 p44Var = (p44) xn0Var.p;
            ArrayList arrayList = (ArrayList) xn0Var.i;
            while (true) {
                int size = arrayList.size() - b2;
                byte b4 = b3;
                while (true) {
                    if (size < 0) {
                        size = i12;
                        break;
                    }
                    if (((q6) arrayList.get(size)).a == 8) {
                        if (b4 != 0) {
                            break;
                        }
                    } else {
                        b4 = b2;
                    }
                    size--;
                }
                if (size == i12) {
                    break;
                }
                int i13 = size + 1;
                xn0 xn0Var2 = (xn0) p44Var.m;
                v9 v9Var2 = (v9) xn0Var2.m;
                q6 q6Var = (q6) arrayList.get(size);
                q6 q6Var2 = (q6) arrayList.get(i13);
                p44 p44Var2 = p44Var;
                byte b5 = q6Var2.a;
                if (b5 == b2) {
                    ju3Var3 = ju3Var3;
                    bm6Var4 = bm6Var4;
                    int i14 = q6Var.c;
                    int i15 = q6Var2.b;
                    int i16 = i14 < i15 ? -1 : 0;
                    int i17 = q6Var.b;
                    if (i17 < i15) {
                        i16++;
                    }
                    if (i15 <= i17) {
                        q6Var.b = i17 + q6Var2.c;
                    }
                    int i18 = q6Var2.b;
                    if (i18 <= i14) {
                        q6Var.c = i14 + q6Var2.c;
                    }
                    q6Var2.b = i18 + i16;
                    arrayList.set(size, q6Var2);
                    arrayList.set(i13, q6Var);
                } else if (b5 == 2) {
                    ju3Var3 = ju3Var3;
                    bm6Var4 = bm6Var4;
                    int i19 = q6Var.b;
                    int i20 = q6Var.c;
                    int i21 = q6Var2.b;
                    if (i19 < i20) {
                        z4 = i21 == i19 && q6Var2.c == i20 - i19;
                        z5 = false;
                    } else {
                        z4 = i21 == i20 + 1 && q6Var2.c == i19 - i20;
                        z5 = true;
                    }
                    if (i20 < i21) {
                        i21--;
                        q6Var2.b = i21;
                    } else {
                        int i22 = q6Var2.c;
                        if (i20 < i21 + i22) {
                            q6Var2.c = i22 - 1;
                            q6Var.a = (byte) 2;
                            q6Var.c = 1;
                            if (q6Var2.c == 0) {
                                arrayList.remove(i13);
                                v9Var2.o(q6Var2);
                            }
                        }
                    }
                    int i23 = q6Var.b;
                    if (i23 <= i21) {
                        q6Var2.b = i21 + 1;
                    } else {
                        int i24 = i21 + q6Var2.c;
                        if (i23 < i24) {
                            q6VarF = xn0Var2.F(2, i23 + 1, i24 - i23);
                            q6Var2.c = q6Var.b - q6Var2.b;
                        }
                        if (z4) {
                            arrayList.set(size, q6Var2);
                            arrayList.remove(i13);
                            v9Var2.o(q6Var);
                        } else {
                            if (z5) {
                                if (q6VarF != null) {
                                    i7 = q6Var.b;
                                    if (i7 > q6VarF.b) {
                                        q6Var.b = i7 - q6VarF.c;
                                    }
                                    i8 = q6Var.c;
                                    if (i8 > q6VarF.b) {
                                        q6Var.c = i8 - q6VarF.c;
                                    }
                                }
                                i5 = q6Var.b;
                                if (i5 > q6Var2.b) {
                                    q6Var.b = i5 - q6Var2.c;
                                }
                                i6 = q6Var.c;
                                if (i6 > q6Var2.b) {
                                    q6Var.c = i6 - q6Var2.c;
                                }
                            } else {
                                if (q6VarF != null) {
                                    i3 = q6Var.b;
                                    if (i3 >= q6VarF.b) {
                                        q6Var.b = i3 - q6VarF.c;
                                    }
                                    i4 = q6Var.c;
                                    if (i4 >= q6VarF.b) {
                                        q6Var.c = i4 - q6VarF.c;
                                    }
                                }
                                i = q6Var.b;
                                if (i >= q6Var2.b) {
                                    q6Var.b = i - q6Var2.c;
                                }
                                i2 = q6Var.c;
                                if (i2 >= q6Var2.b) {
                                    q6Var.c = i2 - q6Var2.c;
                                }
                            }
                            arrayList.set(size, q6Var2);
                            if (q6Var.b != q6Var.c) {
                                arrayList.set(i13, q6Var);
                            } else {
                                arrayList.remove(i13);
                            }
                            if (q6VarF != null) {
                                arrayList.add(size, q6VarF);
                            }
                        }
                    }
                    q6VarF = null;
                    if (z4) {
                        arrayList.set(size, q6Var2);
                        arrayList.remove(i13);
                        v9Var2.o(q6Var);
                    } else {
                        if (z5) {
                            if (q6VarF != null) {
                                i7 = q6Var.b;
                                if (i7 > q6VarF.b) {
                                    q6Var.b = i7 - q6VarF.c;
                                }
                                i8 = q6Var.c;
                                if (i8 > q6VarF.b) {
                                    q6Var.c = i8 - q6VarF.c;
                                }
                            }
                            i5 = q6Var.b;
                            if (i5 > q6Var2.b) {
                                q6Var.b = i5 - q6Var2.c;
                            }
                            i6 = q6Var.c;
                            if (i6 > q6Var2.b) {
                                q6Var.c = i6 - q6Var2.c;
                            }
                        } else {
                            if (q6VarF != null) {
                                i3 = q6Var.b;
                                if (i3 >= q6VarF.b) {
                                    q6Var.b = i3 - q6VarF.c;
                                }
                                i4 = q6Var.c;
                                if (i4 >= q6VarF.b) {
                                    q6Var.c = i4 - q6VarF.c;
                                }
                            }
                            i = q6Var.b;
                            if (i >= q6Var2.b) {
                                q6Var.b = i - q6Var2.c;
                            }
                            i2 = q6Var.c;
                            if (i2 >= q6Var2.b) {
                                q6Var.c = i2 - q6Var2.c;
                            }
                        }
                        arrayList.set(size, q6Var2);
                        if (q6Var.b != q6Var.c) {
                            arrayList.set(i13, q6Var);
                        } else {
                            arrayList.remove(i13);
                        }
                        if (q6VarF != null) {
                            arrayList.add(size, q6VarF);
                        }
                    }
                } else if (b5 != 4) {
                    ju3Var3 = ju3Var3;
                    bm6Var4 = bm6Var4;
                } else {
                    int i25 = q6Var.c;
                    int i26 = q6Var2.b;
                    if (i25 < i26) {
                        q6Var2.b = i26 - 1;
                    } else {
                        int i27 = q6Var2.c;
                        if (i25 < i26 + i27) {
                            q6Var2.c = i27 - 1;
                            q6VarF2 = xn0Var2.F(4, q6Var.b, 1);
                        }
                        i9 = q6Var.b;
                        i10 = q6Var2.b;
                        if (i9 <= i10) {
                            q6Var2.b = i10 + 1;
                        } else {
                            i11 = i10 + q6Var2.c;
                            if (i9 < i11) {
                                int i28 = i11 - i9;
                                q6VarF3 = xn0Var2.F(4, i9 + 1, i28);
                                q6Var2.c -= i28;
                            }
                            arrayList.set(i13, q6Var);
                            if (q6Var2.c > 0) {
                                arrayList.set(size, q6Var2);
                            } else {
                                arrayList.remove(size);
                                v9Var2.o(q6Var2);
                            }
                            if (q6VarF2 != null) {
                                arrayList.add(size, q6VarF2);
                            }
                            if (q6VarF3 != null) {
                                arrayList.add(size, q6VarF3);
                            }
                        }
                        q6VarF3 = null;
                        arrayList.set(i13, q6Var);
                        if (q6Var2.c > 0) {
                            arrayList.set(size, q6Var2);
                        } else {
                            arrayList.remove(size);
                            v9Var2.o(q6Var2);
                        }
                        if (q6VarF2 != null) {
                            arrayList.add(size, q6VarF2);
                        }
                        if (q6VarF3 != null) {
                            arrayList.add(size, q6VarF3);
                        }
                    }
                    q6VarF2 = null;
                    i9 = q6Var.b;
                    i10 = q6Var2.b;
                    if (i9 <= i10) {
                        q6Var2.b = i10 + 1;
                    } else {
                        i11 = i10 + q6Var2.c;
                        if (i9 < i11) {
                            int i29 = i11 - i9;
                            q6VarF3 = xn0Var2.F(4, i9 + 1, i29);
                            q6Var2.c -= i29;
                        }
                        arrayList.set(i13, q6Var);
                        if (q6Var2.c > 0) {
                            arrayList.set(size, q6Var2);
                        } else {
                            arrayList.remove(size);
                            v9Var2.o(q6Var2);
                        }
                        if (q6VarF2 != null) {
                            arrayList.add(size, q6VarF2);
                        }
                        if (q6VarF3 != null) {
                            arrayList.add(size, q6VarF3);
                        }
                    }
                    q6VarF3 = null;
                    arrayList.set(i13, q6Var);
                    if (q6Var2.c > 0) {
                        arrayList.set(size, q6Var2);
                    } else {
                        arrayList.remove(size);
                        v9Var2.o(q6Var2);
                    }
                    if (q6VarF2 != null) {
                        arrayList.add(size, q6VarF2);
                    }
                    if (q6VarF3 != null) {
                        arrayList.add(size, q6VarF3);
                    }
                }
                p44Var = p44Var2;
                ju3Var3 = ju3Var3;
                bm6Var4 = bm6Var4;
                b2 = 1;
                b3 = 0;
                i12 = -1;
            }
            ju3Var = ju3Var3;
            bm6Var = bm6Var4;
            int size2 = arrayList.size();
            for (int i30 = 0; i30 < size2; i30++) {
                q6 q6VarF4 = (q6) arrayList.get(i30);
                byte b6 = q6VarF4.a;
                if (b6 == 1) {
                    xn0Var.G(q6VarF4);
                } else if (b6 == 2) {
                    int i31 = q6VarF4.b;
                    int i32 = q6VarF4.c + i31;
                    int i33 = i31;
                    byte b7 = -1;
                    int i34 = 0;
                    while (i33 < i32) {
                        if (xr5Var.b(i33) != null || xn0Var.o(i33)) {
                            if (b7 == 0) {
                                xn0Var.q(xn0Var.F(2, i31, i34));
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            b = 1;
                        } else {
                            if (b7 == 1) {
                                xn0Var.G(xn0Var.F(2, i31, i34));
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            b = 0;
                        }
                        if (z3) {
                            i33 -= i34;
                            i32 -= i34;
                            i34 = 1;
                        } else {
                            i34++;
                        }
                        i33++;
                        b7 = b;
                    }
                    if (i34 != q6VarF4.c) {
                        v9Var.o(q6VarF4);
                        q6VarF4 = xn0Var.F(2, i31, i34);
                    }
                    if (b7 == 0) {
                        xn0Var.q(q6VarF4);
                    } else {
                        xn0Var.G(q6VarF4);
                    }
                } else if (b6 == 4) {
                    int i35 = q6VarF4.b;
                    int i36 = q6VarF4.c + i35;
                    int i37 = i35;
                    byte b8 = -1;
                    int i38 = 0;
                    while (i35 < i36) {
                        if (xr5Var.b(i35) != null || xn0Var.o(i35)) {
                            if (b8 == 0) {
                                xn0Var.q(xn0Var.F(4, i37, i38));
                                i37 = i35;
                                i38 = 0;
                            }
                            b8 = 1;
                        } else {
                            if (b8 == 1) {
                                xn0Var.G(xn0Var.F(4, i37, i38));
                                i37 = i35;
                                i38 = 0;
                            }
                            b8 = 0;
                        }
                        i38++;
                        i35++;
                    }
                    if (i38 != q6VarF4.c) {
                        v9Var.o(q6VarF4);
                        q6VarF4 = xn0Var.F(4, i37, i38);
                    }
                    if (b8 == 0) {
                        xn0Var.q(q6VarF4);
                    } else {
                        xn0Var.G(q6VarF4);
                    }
                } else if (b6 == 8) {
                    xn0Var.G(q6VarF4);
                }
            }
            arrayList.clear();
        } else {
            ju3Var = ju3Var3;
            bm6Var = bm6Var4;
            xn0Var.p();
        }
        boolean z7 = this.p0 || this.q0;
        if (!this.C || this.S == null || (!(z2 = this.J) && !z7 && !this.w.e)) {
            z = false;
        } else if (z2) {
            this.v.getClass();
            z = false;
        } else {
            z = true;
        }
        ps5Var.i = z;
        ps5Var.j = z && z7 && !this.J && this.S != null && this.w.v0();
        View focusedChild = (this.i0 && hasFocus() && this.v != null) ? getFocusedChild() : null;
        ss5 ss5VarD = (focusedChild == null || (viewX = x(focusedChild)) == null) ? null : D(viewX);
        if (ss5VarD == null) {
            ps5Var.l = -1L;
            ps5Var.k = -1;
            ps5Var.m = -1;
        } else {
            this.v.getClass();
            ps5Var.l = -1L;
            if (this.J) {
                iC = -1;
            } else if (ss5VarD.g()) {
                iC = ss5VarD.d;
            } else {
                RecyclerView recyclerView = ss5VarD.q;
                if (recyclerView == null) {
                    iC = -1;
                } else {
                    iC = recyclerView.C(ss5VarD);
                }
            }
            ps5Var.k = iC;
            View focusedChild2 = ss5VarD.a;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            ps5Var.m = id;
        }
        ps5Var.g = ps5Var.i && this.q0;
        this.q0 = false;
        this.p0 = false;
        ps5Var.f = ps5Var.j;
        ps5Var.d = this.v.a();
        z(this.u0);
        boolean z8 = ps5Var.i;
        byte b9 = 5;
        q84 q84Var = this.p;
        if (z8) {
            int iY = q84Var.y();
            int i39 = 0;
            while (i39 < iY) {
                ss5 ss5VarE = E(q84Var.x(i39));
                if (ss5VarE.n()) {
                    ju3Var2 = ju3Var;
                    bm6Var2 = bm6Var;
                } else if (ss5VarE.e()) {
                    this.v.getClass();
                    ju3Var2 = ju3Var;
                    bm6Var2 = bm6Var;
                } else {
                    cs5 cs5Var = this.S;
                    cs5.b(ss5VarE);
                    ss5VarE.c();
                    cs5Var.getClass();
                    n02 n02Var = new n02(b9);
                    n02Var.b(ss5VarE);
                    bm6Var2 = bm6Var;
                    ap7 ap7VarA = (ap7) bm6Var2.get(ss5VarE);
                    if (ap7VarA == null) {
                        ap7VarA = ap7.a();
                        bm6Var2.put(ss5VarE, ap7VarA);
                    }
                    ap7VarA.b = n02Var;
                    ap7VarA.a |= 4;
                    if (!ps5Var.g || !ss5VarE.j() || ss5VarE.g() || ss5VarE.n() || ss5VarE.e()) {
                        ju3Var2 = ju3Var;
                    } else {
                        this.v.getClass();
                        ju3Var2 = ju3Var;
                        ju3Var2.d(ss5VarE.c, ss5VarE);
                    }
                }
                i39++;
                ju3Var = ju3Var2;
                bm6Var = bm6Var2;
            }
        }
        bm6 bm6Var5 = bm6Var;
        if (ps5Var.j) {
            int iC2 = q84Var.C();
            for (int i40 = 0; i40 < iC2; i40++) {
                ss5 ss5VarE2 = E(q84Var.B(i40));
                if (!ss5VarE2.n() && ss5VarE2.d == -1) {
                    ss5VarE2.d = ss5VarE2.c;
                }
            }
            boolean z9 = ps5Var.e;
            ps5Var.e = false;
            this.w.a0(this.m, ps5Var);
            ps5Var.e = z9;
            for (int i41 = 0; i41 < q84Var.y(); i41++) {
                ss5 ss5VarE3 = E(q84Var.x(i41));
                if (!ss5VarE3.n() && ((ap7Var = (ap7) bm6Var5.get(ss5VarE3)) == null || (ap7Var.a & 4) == 0)) {
                    cs5.b(ss5VarE3);
                    boolean z10 = (ss5VarE3.i & SharedConstants.DefaultBufferSize) != 0;
                    cs5 cs5Var2 = this.S;
                    ss5VarE3.c();
                    cs5Var2.getClass();
                    n02 n02Var2 = new n02(b9);
                    n02Var2.b(ss5VarE3);
                    if (z10) {
                        P(ss5VarE3, n02Var2);
                    } else {
                        ap7 ap7VarA2 = (ap7) bm6Var5.get(ss5VarE3);
                        if (ap7VarA2 == null) {
                            ap7VarA2 = ap7.a();
                            bm6Var5.put(ss5VarE3, ap7VarA2);
                        }
                        ap7VarA2.a |= 2;
                        ap7VarA2.b = n02Var2;
                    }
                }
            }
            h();
        } else {
            h();
        }
        L(true);
        W(false);
        ps5Var.c = (byte) 2;
    }

    public final void n() {
        V();
        K();
        ps5 ps5Var = this.m0;
        ps5Var.a(6);
        this.o.p();
        ps5Var.d = this.v.a();
        ps5Var.b = 0;
        ps5Var.f = false;
        this.w.a0(this.m, ps5Var);
        ps5Var.e = false;
        this.n = null;
        ps5Var.i = ps5Var.i && this.S != null;
        ps5Var.c = (byte) 4;
        L(true);
        W(false);
    }

    public final boolean o(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i, i2, i3, iArr, iArr2);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.L = 0;
        this.A = true;
        this.C = this.C && !isLayoutRequested();
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            fs5Var.f = true;
            fs5Var.P(this);
        }
        this.s0 = false;
        ThreadLocal threadLocal = jh2.p;
        jh2 jh2Var = (jh2) threadLocal.get();
        this.k0 = jh2Var;
        if (jh2Var == null) {
            jh2 jh2Var2 = new jh2();
            jh2Var2.i = new ArrayList();
            jh2Var2.o = new ArrayList();
            this.k0 = jh2Var2;
            WeakHashMap weakHashMap = vo7.a;
            Display display = getDisplay();
            if (isInEditMode() || display == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = display.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            jh2 jh2Var3 = this.k0;
            jh2Var3.n = (long) (1.0E9f / refreshRate);
            threadLocal.set(jh2Var3);
        }
        this.k0.i.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cs5 cs5Var = this.S;
        if (cs5Var != null) {
            cs5Var.e();
        }
        setScrollState(0);
        rs5 rs5Var = this.j0;
        rs5Var.r.removeCallbacks(rs5Var);
        rs5Var.n.abortAnimation();
        this.A = false;
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            fs5Var.f = false;
            fs5Var.Q(this);
        }
        this.z0.clear();
        removeCallbacks(this.A0);
        this.q.getClass();
        while (ap7.d.a() != null) {
        }
        jh2 jh2Var = this.k0;
        if (jh2Var != null) {
            jh2Var.i.remove(this);
            this.k0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((x02) arrayList.get(i)).getClass();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.w != null && !this.F && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.w.d() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.w.c() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.w.d()) {
                    f = -axisValue2;
                } else if (this.w.c()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                S((int) (axisValue * this.g0), (int) (f * this.h0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.F) {
            this.z = null;
            if (y(motionEvent)) {
                R();
                setScrollState(0);
                return true;
            }
            fs5 fs5Var = this.w;
            if (fs5Var != null) {
                boolean zC = fs5Var.c();
                boolean zD = this.w.d();
                VelocityTracker velocityTrackerObtain = this.V;
                if (velocityTrackerObtain == null) {
                    velocityTrackerObtain = VelocityTracker.obtain();
                    this.V = velocityTrackerObtain;
                }
                velocityTrackerObtain.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.G) {
                        this.G = false;
                    }
                    this.U = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    this.b0 = x;
                    this.W = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    this.c0 = y;
                    this.a0 = y;
                    if (this.T == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        X(1);
                    }
                    int[] iArr = this.x0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i = zC;
                    if (zD) {
                        i = (zC ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i, 0);
                } else if (actionMasked == 1) {
                    this.V.clear();
                    X(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.U);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.U + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.T != 1) {
                        int i2 = x2 - this.W;
                        int i3 = y2 - this.a0;
                        if (!zC || Math.abs(i2) <= this.d0) {
                            z = false;
                        } else {
                            this.b0 = x2;
                            z = true;
                        }
                        if (zD && Math.abs(i3) > this.d0) {
                            this.c0 = y2;
                            z = true;
                        }
                        if (z) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    R();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.U = motionEvent.getPointerId(actionIndex);
                    int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.b0 = x3;
                    this.W = x3;
                    int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.c0 = y3;
                    this.a0 = y3;
                } else if (actionMasked == 6) {
                    M(motionEvent);
                }
                if (this.T == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("RV OnLayout");
        l();
        Trace.endSection();
        this.C = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        fs5 fs5Var = this.w;
        if (fs5Var == null) {
            k(i, i2);
            return;
        }
        boolean zK = fs5Var.K();
        ps5 ps5Var = this.m0;
        if (!zK) {
            if (this.B) {
                this.w.b.k(i, i2);
                return;
            }
            if (ps5Var.j) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            yr5 yr5Var = this.v;
            if (yr5Var != null) {
                ps5Var.d = yr5Var.a();
            } else {
                ps5Var.d = 0;
            }
            V();
            this.w.b.k(i, i2);
            W(false);
            ps5Var.f = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.w.b.k(i, i2);
        if ((mode == 1073741824 && mode2 == 1073741824) || this.v == null) {
            return;
        }
        if (ps5Var.c == 1) {
            m();
        }
        this.w.o0(i, i2);
        ps5Var.h = true;
        n();
        this.w.q0(i, i2);
        if (this.w.t0()) {
            this.w.o0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            ps5Var.h = true;
            n();
            this.w.q0(i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (H()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof os5)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        os5 os5Var = (os5) parcelable;
        this.n = os5Var;
        super.onRestoreInstanceState(os5Var.i);
        fs5 fs5Var = this.w;
        if (fs5Var == null || (parcelable2 = this.n.n) == null) {
            return;
        }
        fs5Var.c0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        os5 os5Var = new os5(super.onSaveInstanceState());
        os5 os5Var2 = this.n;
        if (os5Var2 != null) {
            os5Var.n = os5Var2.n;
            return os5Var;
        }
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            os5Var.n = fs5Var.d0();
            return os5Var;
        }
        os5Var.n = null;
        return os5Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.R = null;
        this.P = null;
        this.Q = null;
        this.O = null;
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01f5 A[PHI: r1
      0x01f5: PHI (r1v53 int) = (r1v38 int), (r1v57 int) binds: [B:90:0x01e0, B:95:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zY;
        boolean z;
        if (!this.F && !this.G) {
            x02 x02Var = this.z;
            if (x02Var == null) {
                zY = motionEvent.getAction() == 0 ? false : y(motionEvent);
            } else {
                int i = x02Var.b;
                if (x02Var.v != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean zB = x02Var.b(motionEvent.getX(), motionEvent.getY());
                        boolean zA = x02Var.a(motionEvent.getX(), motionEvent.getY());
                        if (zB || zA) {
                            if (zA) {
                                x02Var.w = (byte) 1;
                                x02Var.p = (int) motionEvent.getX();
                            } else if (zB) {
                                x02Var.w = (byte) 2;
                                x02Var.m = (int) motionEvent.getY();
                            }
                            x02Var.d(2);
                        }
                    } else if (motionEvent.getAction() == 1 && x02Var.v == 2) {
                        x02Var.m = 0.0f;
                        x02Var.p = 0.0f;
                        x02Var.d(1);
                        x02Var.w = (byte) 0;
                    } else if (motionEvent.getAction() == 2 && x02Var.v == 2) {
                        x02Var.e();
                        if (x02Var.w == 1) {
                            float x = motionEvent.getX();
                            int[] iArr = x02Var.y;
                            iArr[0] = i;
                            int i2 = x02Var.q - i;
                            iArr[1] = i2;
                            float fMax = Math.max(i, Math.min(i2, x));
                            if (Math.abs(x02Var.o - fMax) >= 2.0f) {
                                int iC = x02.c(x02Var.p, fMax, iArr, x02Var.s.computeHorizontalScrollRange(), x02Var.s.computeHorizontalScrollOffset(), x02Var.q);
                                if (iC != 0) {
                                    x02Var.s.scrollBy(iC, 0);
                                }
                                x02Var.p = fMax;
                            }
                        }
                        if (x02Var.w == 2) {
                            float y = motionEvent.getY();
                            int[] iArr2 = x02Var.x;
                            iArr2[0] = i;
                            int i3 = x02Var.r - i;
                            iArr2[1] = i3;
                            float fMax2 = Math.max(i, Math.min(i3, y));
                            if (Math.abs(x02Var.l - fMax2) >= 2.0f) {
                                int iC2 = x02.c(x02Var.m, fMax2, iArr2, x02Var.s.computeVerticalScrollRange(), x02Var.s.computeVerticalScrollOffset(), x02Var.r);
                                if (iC2 != 0) {
                                    x02Var.s.scrollBy(0, iC2);
                                }
                                x02Var.m = fMax2;
                            }
                        }
                    }
                }
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.z = null;
                }
                zY = true;
            }
            if (zY) {
                R();
                setScrollState(0);
                return true;
            }
            fs5 fs5Var = this.w;
            if (fs5Var != null) {
                boolean zC = fs5Var.c();
                boolean zD = this.w.d();
                if (this.V == null) {
                    this.V = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.x0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.V.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.V;
                        int i4 = this.f0;
                        velocityTracker.computeCurrentVelocity(1000, i4);
                        float f = zC ? -this.V.getXVelocity(this.U) : 0.0f;
                        float f2 = zD ? -this.V.getYVelocity(this.U) : 0.0f;
                        if (f == 0.0f && f2 == 0.0f) {
                            setScrollState(0);
                        } else {
                            int i5 = (int) f;
                            int i6 = (int) f2;
                            fs5 fs5Var2 = this.w;
                            if (fs5Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.F) {
                                boolean zC2 = fs5Var2.c();
                                boolean zD2 = this.w.d();
                                int i7 = this.e0;
                                if (!zC2 || Math.abs(i5) < i7) {
                                    i5 = 0;
                                }
                                if (!zD2 || Math.abs(i6) < i7) {
                                    i6 = 0;
                                }
                                if (i5 != 0 || i6 != 0) {
                                    float f3 = i5;
                                    float f4 = i6;
                                    if (!dispatchNestedPreFling(f3, f4)) {
                                        boolean z2 = zC2 || zD2;
                                        dispatchNestedFling(f3, f4, z2);
                                        int i8 = zC2;
                                        if (z2) {
                                            if (zD2) {
                                                i8 = (zC2 ? 1 : 0) | 2;
                                            }
                                            getScrollingChildHelper().g(i8, 1);
                                            int i9 = -i4;
                                            int iMax = Math.max(i9, Math.min(i5, i4));
                                            int iMax2 = Math.max(i9, Math.min(i6, i4));
                                            rs5 rs5Var = this.j0;
                                            RecyclerView recyclerView = rs5Var.r;
                                            recyclerView.setScrollState(2);
                                            rs5Var.m = 0;
                                            rs5Var.i = 0;
                                            Interpolator interpolator = rs5Var.o;
                                            wr5 wr5Var = E0;
                                            if (interpolator != wr5Var) {
                                                rs5Var.o = wr5Var;
                                                rs5Var.n = new OverScroller(recyclerView.getContext(), wr5Var);
                                            }
                                            rs5Var.n.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE, Integer.MIN_VALUE, ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE);
                                            if (rs5Var.p) {
                                                rs5Var.q = true;
                                            } else {
                                                RecyclerView recyclerView2 = rs5Var.r;
                                                recyclerView2.removeCallbacks(rs5Var);
                                                WeakHashMap weakHashMap = vo7.a;
                                                recyclerView2.postOnAnimation(rs5Var);
                                            }
                                        }
                                    }
                                }
                            }
                            setScrollState(0);
                        }
                        R();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.U);
                        if (iFindPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.U + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax3 = this.b0 - x2;
                        int iMax4 = this.c0 - y2;
                        if (this.T != 1) {
                            if (zC) {
                                int i10 = this.d0;
                                iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - i10) : Math.min(0, iMax3 + i10);
                                if (iMax3 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            if (zD) {
                                int i11 = this.d0;
                                iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - i11) : Math.min(0, iMax4 + i11);
                                if (iMax4 != 0) {
                                    z = true;
                                }
                            }
                            if (z) {
                                setScrollState(1);
                            }
                        }
                        int i12 = iMax3;
                        int i13 = iMax4;
                        if (this.T == 1) {
                            int[] iArr4 = this.y0;
                            iArr4[0] = 0;
                            iArr4[1] = 0;
                            boolean zO = o(zC ? i12 : 0, zD ? i13 : 0, 0, iArr4, this.w0);
                            int[] iArr5 = this.w0;
                            if (zO) {
                                i12 -= iArr4[0];
                                i13 -= iArr4[1];
                                iArr3[0] = iArr3[0] + iArr5[0];
                                iArr3[1] = iArr3[1] + iArr5[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i14 = i13;
                            this.b0 = x2 - iArr5[0];
                            this.c0 = y2 - iArr5[1];
                            if (S(zC ? i12 : 0, zD ? i14 : 0, motionEvent)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            jh2 jh2Var = this.k0;
                            if (jh2Var != null && (i12 != 0 || i14 != 0)) {
                                jh2Var.a(this, i12, i14);
                            }
                        }
                    } else if (actionMasked == 3) {
                        R();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.U = motionEvent.getPointerId(actionIndex);
                        int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.b0 = x3;
                        this.W = x3;
                        int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.c0 = y3;
                        this.a0 = y3;
                    } else if (actionMasked == 6) {
                        M(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.U = motionEvent.getPointerId(0);
                int x4 = (int) (motionEvent.getX() + 0.5f);
                this.b0 = x4;
                this.W = x4;
                int y4 = (int) (motionEvent.getY() + 0.5f);
                this.c0 = y4;
                this.a0 = y4;
                int i15 = zC;
                if (zD) {
                    i15 = (zC ? 1 : 0) | 2;
                }
                getScrollingChildHelper().g(i15, 0);
                this.V.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().d(i, i2, i3, i4, iArr, i5, iArr2);
    }

    public final void q(int i, int i2) {
        this.M++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        is5 is5Var = this.n0;
        if (is5Var != null) {
            is5Var.a(this);
        }
        ArrayList arrayList = this.o0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((is5) this.o0.get(size)).a(this);
            }
        }
        this.M--;
    }

    public final void r() {
        if (this.R != null) {
            return;
        }
        this.N.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.R = edgeEffect;
        if (this.r) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z) {
        ss5 ss5VarE = E(view);
        if (ss5VarE != null) {
            if (ss5VarE.i()) {
                ss5VarE.i &= -257;
            } else if (!ss5VarE.n()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + ss5VarE + v());
            }
        }
        view.clearAnimation();
        E(view);
        yr5 yr5Var = this.v;
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        this.w.getClass();
        if (!H() && view2 != null) {
            Q(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.w.j0(this, view, rect, z, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((x02) arrayList.get(i)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.D != 0 || this.F) {
            this.E = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s() {
        if (this.O != null) {
            return;
        }
        this.N.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.O = edgeEffect;
        if (this.r) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    @Override // android.view.View
    public final void scrollBy(int i, int i2) {
        fs5 fs5Var = this.w;
        if (fs5Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.F) {
            return;
        }
        boolean zC = fs5Var.c();
        boolean zD = this.w.d();
        if (zC || zD) {
            if (!zC) {
                i = 0;
            }
            if (!zD) {
                i2 = 0;
            }
            S(i, i2, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!H()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
            this.H |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        }
    }

    public void setAccessibilityDelegateCompat(us5 us5Var) {
        this.t0 = us5Var;
        vo7.e(this, us5Var);
    }

    public void setAdapter(yr5 yr5Var) {
        setLayoutFrozen(false);
        yr5 yr5Var2 = this.v;
        ns5 ns5Var = this.i;
        if (yr5Var2 != null) {
            yr5Var2.a.unregisterObserver(ns5Var);
            this.v.getClass();
        }
        cs5 cs5Var = this.S;
        if (cs5Var != null) {
            cs5Var.e();
        }
        fs5 fs5Var = this.w;
        ls5 ls5Var = this.m;
        if (fs5Var != null) {
            fs5Var.f0(ls5Var);
            this.w.g0(ls5Var);
        }
        ls5Var.a.clear();
        ls5Var.d();
        xn0 xn0Var = this.o;
        xn0Var.H((ArrayList) xn0Var.i);
        xn0Var.H((ArrayList) xn0Var.n);
        yr5 yr5Var3 = this.v;
        this.v = yr5Var;
        if (yr5Var != null) {
            yr5Var.a.registerObserver(ns5Var);
        }
        yr5 yr5Var4 = this.v;
        ls5Var.a.clear();
        ls5Var.d();
        ks5 ks5VarC = ls5Var.c();
        if (yr5Var3 != null) {
            ks5VarC.b--;
        }
        if (ks5VarC.b == 0) {
            SparseArray sparseArray = ks5VarC.a;
            for (int i = 0; i < sparseArray.size(); i++) {
                ((js5) sparseArray.valueAt(i)).a.clear();
            }
        }
        if (yr5Var4 != null) {
            ks5VarC.b++;
        }
        this.m0.e = true;
        O(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(as5 as5Var) {
        if (as5Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.r) {
            this.R = null;
            this.P = null;
            this.Q = null;
            this.O = null;
        }
        this.r = z;
        super.setClipToPadding(z);
        if (this.C) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(bs5 bs5Var) {
        bs5Var.getClass();
        this.N = bs5Var;
        this.R = null;
        this.P = null;
        this.Q = null;
        this.O = null;
    }

    public void setHasFixedSize(boolean z) {
        this.B = z;
    }

    public void setItemAnimator(cs5 cs5Var) {
        cs5 cs5Var2 = this.S;
        if (cs5Var2 != null) {
            cs5Var2.e();
            this.S.a = null;
        }
        this.S = cs5Var;
        if (cs5Var != null) {
            cs5Var.a = this.r0;
        }
    }

    public void setItemViewCacheSize(int i) {
        ls5 ls5Var = this.m;
        ls5Var.e = i;
        ls5Var.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(fs5 fs5Var) {
        RecyclerView recyclerView;
        if (fs5Var == this.w) {
            return;
        }
        setScrollState(0);
        rs5 rs5Var = this.j0;
        rs5Var.r.removeCallbacks(rs5Var);
        rs5Var.n.abortAnimation();
        fs5 fs5Var2 = this.w;
        ls5 ls5Var = this.m;
        if (fs5Var2 != null) {
            cs5 cs5Var = this.S;
            if (cs5Var != null) {
                cs5Var.e();
            }
            this.w.f0(ls5Var);
            this.w.g0(ls5Var);
            ls5Var.a.clear();
            ls5Var.d();
            if (this.A) {
                fs5 fs5Var3 = this.w;
                fs5Var3.f = false;
                fs5Var3.Q(this);
            }
            this.w.r0(null);
            this.w = null;
        } else {
            ls5Var.a.clear();
            ls5Var.d();
        }
        q84 q84Var = this.p;
        ((pj0) q84Var.n).L();
        ArrayList arrayList = (ArrayList) q84Var.o;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = ((xr5) q84Var.m).a;
            if (size < 0) {
                break;
            }
            ss5 ss5VarE = E((View) arrayList.get(size));
            if (ss5VarE != null) {
                int i = ss5VarE.o;
                if (recyclerView.H()) {
                    ss5VarE.p = i;
                    recyclerView.z0.add(ss5VarE);
                } else {
                    View view = ss5VarE.a;
                    WeakHashMap weakHashMap = vo7.a;
                    view.setImportantForAccessibility(i);
                }
                ss5VarE.o = 0;
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            E(childAt);
            yr5 yr5Var = recyclerView.v;
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.w = fs5Var;
        if (fs5Var != null) {
            if (fs5Var.b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(fs5Var);
                hs6.k(sb, " is already attached to a RecyclerView:", fs5Var.b.v());
                return;
            } else {
                fs5Var.r0(this);
                if (this.A) {
                    fs5 fs5Var4 = this.w;
                    fs5Var4.f = true;
                    fs5Var4.P(this);
                }
            }
        }
        ls5Var.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            ed0.j("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        ur4 scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            ViewGroup viewGroup = scrollingChildHelper.c;
            WeakHashMap weakHashMap = vo7.a;
            oo7.j(viewGroup);
        }
        scrollingChildHelper.d = z;
    }

    public void setOnFlingListener(hs5 hs5Var) {
    }

    @Deprecated
    public void setOnScrollListener(is5 is5Var) {
        this.n0 = is5Var;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.i0 = z;
    }

    public void setRecycledViewPool(ks5 ks5Var) {
        ls5 ls5Var = this.m;
        ks5 ks5Var2 = ls5Var.g;
        if (ks5Var2 != null) {
            ks5Var2.b--;
        }
        ls5Var.g = ks5Var;
        if (ks5Var == null || ls5Var.h.getAdapter() == null) {
            return;
        }
        ls5Var.g.b++;
    }

    public void setRecyclerListener(ms5 ms5Var) {
    }

    public void setScrollState(int i) {
        if (i == this.T) {
            return;
        }
        this.T = i;
        if (i != 2) {
            rs5 rs5Var = this.j0;
            rs5Var.r.removeCallbacks(rs5Var);
            rs5Var.n.abortAnimation();
        }
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            fs5Var.e0(i);
        }
        ArrayList arrayList = this.o0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((is5) this.o0.get(size)).getClass();
            }
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.d0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.d0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(qs5 qs5Var) {
        this.m.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return getScrollingChildHelper().g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.F) {
            f("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.F = false;
                if (this.E && this.w != null && this.v != null) {
                    requestLayout();
                }
                this.E = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.F = true;
            this.G = true;
            setScrollState(0);
            rs5 rs5Var = this.j0;
            rs5Var.r.removeCallbacks(rs5Var);
            rs5Var.n.abortAnimation();
        }
    }

    public final void t() {
        if (this.Q != null) {
            return;
        }
        this.N.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.Q = edgeEffect;
        if (this.r) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void u() {
        if (this.P != null) {
            return;
        }
        this.N.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.P = edgeEffect;
        if (this.r) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String v() {
        return Stream.ID_UNKNOWN + super.toString() + ", adapter:" + this.v + ", layout:" + this.w + ", context:" + getContext();
    }

    public final void w(ps5 ps5Var) {
        if (getScrollState() != 2) {
            ps5Var.getClass();
            return;
        }
        OverScroller overScroller = this.j0.n;
        overScroller.getFinalX();
        overScroller.getCurrX();
        ps5Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View x(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[SYNTHETIC] */
    public final boolean y(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.y;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            x02 x02Var = (x02) arrayList.get(i);
            byte b = x02Var.v;
            if (b == 1) {
                boolean zB = x02Var.b(motionEvent.getX(), motionEvent.getY());
                boolean zA = x02Var.a(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zB || zA)) {
                    if (zA) {
                        x02Var.w = (byte) 1;
                        x02Var.p = (int) motionEvent.getX();
                    } else if (zB) {
                        x02Var.w = (byte) 2;
                        x02Var.m = (int) motionEvent.getY();
                    }
                    x02Var.d(2);
                    if (action != 3) {
                        this.z = x02Var;
                        return true;
                    }
                }
            } else if (b != 2) {
                continue;
            } else if (action != 3) {
                this.z = x02Var;
                return true;
            }
        }
        return false;
    }

    public final void z(int[] iArr) {
        q84 q84Var = this.p;
        int iY = q84Var.y();
        if (iY == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = ManifestCreatorCache.DEFAULT_MAXIMUM_SIZE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < iY; i3++) {
            ss5 ss5VarE = E(q84Var.x(i3));
            if (!ss5VarE.n()) {
                int iB = ss5VarE.b();
                if (iB < i) {
                    i = iB;
                }
                if (iB > i2) {
                    i2 = iB;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        fs5 fs5Var = this.w;
        if (fs5Var != null) {
            return fs5Var.s(layoutParams);
        }
        ed0.l("RecyclerView has no LayoutManager".concat(v()));
        return null;
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
