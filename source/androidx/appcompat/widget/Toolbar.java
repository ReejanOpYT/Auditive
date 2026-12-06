package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.auditive.app.R;
import defpackage.ao;
import defpackage.b74;
import defpackage.bo;
import defpackage.cb7;
import defpackage.db7;
import defpackage.dm0;
import defpackage.fp;
import defpackage.id2;
import defpackage.k4;
import defpackage.l5;
import defpackage.po5;
import defpackage.q84;
import defpackage.rz5;
import defpackage.so7;
import defpackage.t51;
import defpackage.t94;
import defpackage.ta7;
import defpackage.ua7;
import defpackage.up7;
import defpackage.va7;
import defpackage.vo7;
import defpackage.wa7;
import defpackage.x4;
import defpackage.xa7;
import defpackage.xd;
import defpackage.xx6;
import defpackage.y94;
import defpackage.ya7;
import defpackage.za7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.mozilla.javascript.Token;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public int A;
    public int B;
    public int C;
    public int D;
    public rz5 E;
    public int F;
    public int G;
    public final int H;
    public CharSequence I;
    public CharSequence J;
    public ColorStateList K;
    public ColorStateList L;
    public boolean M;
    public boolean N;
    public final ArrayList O;
    public final ArrayList P;
    public final int[] Q;
    public final q84 R;
    public ArrayList S;
    public final ua7 T;
    public cb7 U;
    public x4 V;
    public wa7 W;
    public boolean a0;
    public OnBackInvokedCallback b0;
    public OnBackInvokedDispatcher c0;
    public boolean d0;
    public final xd e0;
    public ActionMenuView i;
    public fp m;
    public fp n;
    public ao o;
    public bo p;
    public final Drawable q;
    public final CharSequence r;
    public ao s;
    public View t;
    public Context u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public final int z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.H = 8388627;
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.Q = new int[2];
        this.R = new q84(new ta7(this, (byte) 1));
        this.S = new ArrayList();
        this.T = new ua7(this);
        this.e0 = new xd((Object) this, (byte) 19);
        Context context2 = getContext();
        int[] iArr = po5.x;
        dm0 dm0VarI0 = dm0.i0(context2, attributeSet, iArr, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) dm0VarI0.n;
        WeakHashMap weakHashMap = vo7.a;
        so7.b(this, context, iArr, attributeSet, typedArray, R.attr.toolbarStyle, 0);
        TypedArray typedArray2 = (TypedArray) dm0VarI0.n;
        this.w = typedArray2.getResourceId(28, 0);
        this.x = typedArray2.getResourceId(19, 0);
        this.H = typedArray2.getInteger(0, 8388627);
        this.y = typedArray2.getInteger(2, 48);
        int dimensionPixelOffset = typedArray2.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray2.hasValue(27) ? typedArray2.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.D = dimensionPixelOffset;
        this.C = dimensionPixelOffset;
        this.B = dimensionPixelOffset;
        this.A = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray2.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.A = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray2.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.B = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray2.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.C = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray2.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.D = dimensionPixelOffset5;
        }
        this.z = typedArray2.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray2.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray2.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray2.getDimensionPixelSize(8, 0);
        d();
        rz5 rz5Var = this.E;
        rz5Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            rz5Var.e = dimensionPixelSize;
            rz5Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            rz5Var.f = dimensionPixelSize2;
            rz5Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            rz5Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.F = typedArray2.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.G = typedArray2.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.q = dm0VarI0.O(4);
        this.r = typedArray2.getText(3);
        CharSequence text = typedArray2.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray2.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.u = getContext();
        setPopupTheme(typedArray2.getResourceId(17, 0));
        Drawable drawableO = dm0VarI0.O(16);
        if (drawableO != null) {
            setNavigationIcon(drawableO);
        }
        CharSequence text3 = typedArray2.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableO2 = dm0VarI0.O(11);
        if (drawableO2 != null) {
            setLogo(drawableO2);
        }
        CharSequence text4 = typedArray2.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray2.hasValue(29)) {
            setTitleTextColor(dm0VarI0.L(29));
        }
        if (typedArray2.hasValue(20)) {
            setSubtitleTextColor(dm0VarI0.L(20));
        }
        if (typedArray2.hasValue(14)) {
            getMenuInflater().inflate(typedArray2.getResourceId(14, 0), getMenu());
        }
        dm0VarI0.m0();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new xx6(getContext());
    }

    public static xa7 h() {
        xa7 xa7Var = new xa7(-2, -2);
        xa7Var.b = (byte) 0;
        xa7Var.a = 8388627;
        return xa7Var;
    }

    public static xa7 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof xa7;
        if (z) {
            xa7 xa7Var = (xa7) layoutParams;
            xa7 xa7Var2 = new xa7(xa7Var);
            xa7Var2.b = (byte) 0;
            xa7Var2.b = xa7Var.b;
            return xa7Var2;
        }
        if (z) {
            xa7 xa7Var3 = new xa7((xa7) layoutParams);
            xa7Var3.b = (byte) 0;
            return xa7Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            xa7 xa7Var4 = new xa7(layoutParams);
            xa7Var4.b = (byte) 0;
            return xa7Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        xa7 xa7Var5 = new xa7(marginLayoutParams);
        xa7Var5.b = (byte) 0;
        ((ViewGroup.MarginLayoutParams) xa7Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) xa7Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) xa7Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) xa7Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return xa7Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        WeakHashMap weakHashMap = vo7.a;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                xa7 xa7Var = (xa7) childAt.getLayoutParams();
                if (xa7Var.b == 0 && s(childAt)) {
                    int i3 = xa7Var.a;
                    WeakHashMap weakHashMap2 = vo7.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            xa7 xa7Var2 = (xa7) childAt2.getLayoutParams();
            if (xa7Var2.b == 0 && s(childAt2)) {
                int i5 = xa7Var2.a;
                WeakHashMap weakHashMap3 = vo7.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        xa7 xa7VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            xa7VarI = h();
        } else {
            xa7VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (xa7) layoutParams;
        }
        xa7VarI.b = (byte) 1;
        if (!z || this.t == null) {
            addView(view, xa7VarI);
        } else {
            view.setLayoutParams(xa7VarI);
            this.P.add(view);
        }
    }

    public final void c() {
        if (this.s == null) {
            ao aoVar = new ao(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.s = aoVar;
            aoVar.setImageDrawable(this.q);
            this.s.setContentDescription(this.r);
            xa7 xa7VarH = h();
            xa7VarH.a = (this.y & Token.ASSIGN_MOD) | 8388611;
            xa7VarH.b = (byte) 2;
            this.s.setLayoutParams(xa7VarH);
            this.s.setOnClickListener(new k4(this, (byte) 7));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof xa7);
    }

    public final void d() {
        if (this.E == null) {
            rz5 rz5Var = new rz5();
            rz5Var.a = 0;
            rz5Var.b = 0;
            rz5Var.c = Integer.MIN_VALUE;
            rz5Var.d = Integer.MIN_VALUE;
            rz5Var.e = 0;
            rz5Var.f = 0;
            rz5Var.g = false;
            rz5Var.h = false;
            this.E = rz5Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.i;
        if (actionMenuView.A == null) {
            t94 t94Var = (t94) actionMenuView.getMenu();
            if (this.W == null) {
                this.W = new wa7(this);
            }
            this.i.setExpandedActionViewsExclusive(true);
            t94Var.b(this.W, this.u);
            t();
        }
    }

    public final void f() {
        if (this.i == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.i = actionMenuView;
            actionMenuView.setPopupTheme(this.v);
            this.i.setOnMenuItemClickListener(this.T);
            ActionMenuView actionMenuView2 = this.i;
            ua7 ua7Var = new ua7(this);
            actionMenuView2.getClass();
            actionMenuView2.F = ua7Var;
            xa7 xa7VarH = h();
            xa7VarH.a = (this.y & Token.ASSIGN_MOD) | 8388613;
            this.i.setLayoutParams(xa7VarH);
            b(this.i, false);
        }
    }

    public final void g() {
        if (this.o == null) {
            this.o = new ao(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            xa7 xa7VarH = h();
            xa7VarH.a = (this.y & Token.ASSIGN_MOD) | 8388611;
            this.o.setLayoutParams(xa7VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        xa7 xa7Var = new xa7(context, attributeSet);
        xa7Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, po5.b);
        xa7Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        xa7Var.b = (byte) 0;
        return xa7Var;
    }

    public CharSequence getCollapseContentDescription() {
        ao aoVar = this.s;
        if (aoVar != null) {
            return aoVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ao aoVar = this.s;
        if (aoVar != null) {
            return aoVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        rz5 rz5Var = this.E;
        if (rz5Var != null) {
            return rz5Var.g ? rz5Var.a : rz5Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.G;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        rz5 rz5Var = this.E;
        if (rz5Var != null) {
            return rz5Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        rz5 rz5Var = this.E;
        if (rz5Var != null) {
            return rz5Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        rz5 rz5Var = this.E;
        if (rz5Var != null) {
            return rz5Var.g ? rz5Var.b : rz5Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.F;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        t94 t94Var;
        ActionMenuView actionMenuView = this.i;
        return (actionMenuView == null || (t94Var = actionMenuView.A) == null || !t94Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.G, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = vo7.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = vo7.a;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.F, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        bo boVar = this.p;
        if (boVar != null) {
            return boVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        bo boVar = this.p;
        if (boVar != null) {
            return boVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.i.getMenu();
    }

    public View getNavButtonView() {
        return this.o;
    }

    public CharSequence getNavigationContentDescription() {
        ao aoVar = this.o;
        if (aoVar != null) {
            return aoVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ao aoVar = this.o;
        if (aoVar != null) {
            return aoVar.getDrawable();
        }
        return null;
    }

    public x4 getOuterActionMenuPresenter() {
        return this.V;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.i.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.u;
    }

    public int getPopupTheme() {
        return this.v;
    }

    public CharSequence getSubtitle() {
        return this.J;
    }

    public final TextView getSubtitleTextView() {
        return this.n;
    }

    public CharSequence getTitle() {
        return this.I;
    }

    public int getTitleMarginBottom() {
        return this.D;
    }

    public int getTitleMarginEnd() {
        return this.B;
    }

    public int getTitleMarginStart() {
        return this.A;
    }

    public int getTitleMarginTop() {
        return this.C;
    }

    public final TextView getTitleTextView() {
        return this.m;
    }

    public t51 getWrapper() {
        Drawable drawable;
        cb7 cb7Var = this.U;
        if (cb7Var == null) {
            cb7Var = new cb7();
            cb7Var.n = 0;
            cb7Var.a = this;
            cb7Var.h = getTitle();
            cb7Var.i = getSubtitle();
            cb7Var.g = cb7Var.h != null;
            cb7Var.f = getNavigationIcon();
            dm0 dm0VarI0 = dm0.i0(getContext(), null, po5.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) dm0VarI0.n;
            cb7Var.o = dm0VarI0.O(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                cb7Var.g = true;
                cb7Var.h = text;
                if ((cb7Var.b & 8) != 0) {
                    setTitle(text);
                    if (cb7Var.g) {
                        vo7.f(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                cb7Var.i = text2;
                if ((cb7Var.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableO = dm0VarI0.O(20);
            if (drawableO != null) {
                cb7Var.e = drawableO;
                cb7Var.c();
            }
            Drawable drawableO2 = dm0VarI0.O(17);
            if (drawableO2 != null) {
                cb7Var.d = drawableO2;
                cb7Var.c();
            }
            if (cb7Var.f == null && (drawable = cb7Var.o) != null) {
                cb7Var.f = drawable;
                if ((cb7Var.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            cb7Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = cb7Var.c;
                if (view != null && (cb7Var.b & 16) != 0) {
                    removeView(view);
                }
                cb7Var.c = viewInflate;
                if (viewInflate != null && (cb7Var.b & 16) != 0) {
                    addView(viewInflate);
                }
                cb7Var.a(cb7Var.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.E.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.w = resourceId2;
                fp fpVar = this.m;
                if (fpVar != null) {
                    fpVar.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.x = resourceId3;
                fp fpVar2 = this.n;
                if (fpVar2 != null) {
                    fpVar2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            dm0VarI0.m0();
            if (R.string.abc_action_bar_up_description != cb7Var.n) {
                cb7Var.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = cb7Var.n;
                    cb7Var.j = i != 0 ? getContext().getString(i) : null;
                    cb7Var.b();
                }
            }
            cb7Var.j = getNavigationContentDescription();
            setNavigationOnClickListener(new b74(cb7Var));
            this.U = cb7Var;
        }
        return cb7Var;
    }

    public final int j(View view, int i) {
        xa7 xa7Var = (xa7) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = xa7Var.a & Token.ASSIGN_MOD;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.H & Token.ASSIGN_MOD;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) xa7Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) xa7Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) xa7Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final void m() {
        Iterator it = this.S.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.R.n).iterator();
        while (it2.hasNext()) {
            ((id2) it2.next()).a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.S = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.P.contains(view);
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        xa7 xa7Var = (xa7) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) xa7Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) xa7Var).rightMargin + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.e0);
        t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.N = false;
        }
        if (!this.N) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.N = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.N = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0270  */
    /* JADX WARN: Code duplicated, block: B:105:0x0273  */
    /* JADX WARN: Code duplicated, block: B:108:0x0285 A[LOOP:0: B:107:0x0283->B:108:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x029d A[LOOP:1: B:110:0x029b->B:111:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd A[LOOP:2: B:113:0x02bb->B:114:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:123:0x0310 A[LOOP:3: B:122:0x030e->B:123:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x0228  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iO;
        int iP;
        int iMax;
        int iMin;
        boolean zS;
        boolean zS2;
        int measuredHeight;
        fp fpVar;
        fp fpVar2;
        xa7 xa7Var;
        xa7 xa7Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int size;
        int iO2;
        int i18;
        int size2;
        int i19;
        int i20;
        int size3;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        bo boVar;
        View view;
        ActionMenuView actionMenuView;
        ao aoVar;
        WeakHashMap weakHashMap = vo7.a;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.Q;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (s(this.o)) {
            ao aoVar2 = this.o;
            if (z3) {
                iP = p(aoVar2, i26, iMin2, iArr);
                iO = paddingLeft;
            } else {
                iO = o(aoVar2, paddingLeft, iMin2, iArr);
            }
            if (s(this.s)) {
                aoVar = this.s;
                if (z3) {
                    iP = p(aoVar, iP, iMin2, iArr);
                } else {
                    iO = o(aoVar, iO, iMin2, iArr);
                }
            }
            if (s(this.i)) {
                actionMenuView = this.i;
                if (z3) {
                    iO = o(actionMenuView, iO, iMin2, iArr);
                } else {
                    iP = p(actionMenuView, iP, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iO);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iP));
            iMax = Math.max(iO, currentContentInsetLeft);
            iMin = Math.min(iP, i26 - currentContentInsetRight);
            if (s(this.t)) {
                view = this.t;
                if (z3) {
                    iMin = p(view, iMin, iMin2, iArr);
                } else {
                    iMax = o(view, iMax, iMin2, iArr);
                }
            }
            if (s(this.p)) {
                boVar = this.p;
                if (z3) {
                    iMin = p(boVar, iMin, iMin2, iArr);
                } else {
                    iMax = o(boVar, iMax, iMin2, iArr);
                }
            }
            zS = s(this.m);
            zS2 = s(this.n);
            if (zS) {
                xa7 xa7Var3 = (xa7) this.m.getLayoutParams();
                measuredHeight = this.m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) xa7Var3).topMargin + ((ViewGroup.MarginLayoutParams) xa7Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zS2) {
                xa7 xa7Var4 = (xa7) this.n.getLayoutParams();
                measuredHeight = this.n.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) xa7Var4).topMargin + ((ViewGroup.MarginLayoutParams) xa7Var4).bottomMargin + measuredHeight;
            }
            if (zS || zS2) {
                if (zS) {
                    fpVar = this.m;
                } else {
                    fpVar = this.n;
                }
                if (zS2) {
                    fpVar2 = this.n;
                } else {
                    fpVar2 = this.m;
                }
                xa7Var = (xa7) fpVar.getLayoutParams();
                xa7Var2 = (xa7) fpVar2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zS && this.m.getMeasuredWidth() > 0) || (zS2 && this.n.getMeasuredWidth() > 0);
                i6 = this.H & Token.ASSIGN_MOD;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) xa7Var).topMargin + this.C;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) xa7Var).topMargin + this.C;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) xa7Var).bottomMargin;
                        i17 = this.D;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) xa7Var2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) xa7Var2).bottomMargin) - this.D) - i5;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.A;
                    } else {
                        i11 = 0;
                    }
                    int i27 = i11 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zS) {
                        xa7 xa7Var5 = (xa7) this.m.getLayoutParams();
                        int measuredWidth2 = iMin - this.m.getMeasuredWidth();
                        int measuredHeight2 = this.m.getMeasuredHeight() + paddingTop;
                        this.m.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.B;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) xa7Var5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zS2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((xa7) this.n.getLayoutParams())).topMargin;
                        this.n.layout(iMin - this.n.getMeasuredWidth(), i28, iMin, this.n.getMeasuredHeight() + i28);
                        i13 = iMin - this.B;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = i7;
                } else {
                    if (z2) {
                        i8 = this.A;
                    } else {
                        i8 = 0;
                    }
                    int i29 = i8 - iArr[0];
                    iMax = Math.max(0, i29) + i7;
                    iArr[0] = Math.max(0, -i29);
                    if (zS) {
                        xa7 xa7Var6 = (xa7) this.m.getLayoutParams();
                        int measuredWidth3 = this.m.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.m.getMeasuredHeight() + paddingTop;
                        this.m.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.B;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) xa7Var6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zS2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((xa7) this.n.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.n.getMeasuredWidth() + iMax;
                        this.n.layout(iMax, i30, measuredWidth4, this.n.getMeasuredHeight() + i30);
                        i10 = measuredWidth4 + this.B;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            }
            arrayList = this.O;
            a(arrayList, 3);
            size = arrayList.size();
            iO2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iO2 = o((View) arrayList.get(i18), iO2, iMin2, iArr);
            }
            a(arrayList, 5);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = p((View) arrayList.get(i19), iMin, iMin2, iArr);
            }
            a(arrayList, 1);
            int i31 = iArr[0];
            i20 = iArr[1];
            size3 = arrayList.size();
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view2 = (View) arrayList.get(i22);
                xa7 xa7Var7 = (xa7) view2.getLayoutParams();
                int i32 = i20;
                int i33 = ((ViewGroup.MarginLayoutParams) xa7Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) xa7Var7).rightMargin - i32;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i21 = iMax5;
                i20 = iMax6;
            }
            i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iO2) {
                if (i25 > iMin) {
                    iO2 = i24 - (i25 - iMin);
                } else {
                    iO2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iO2 = o((View) arrayList.get(i23), iO2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iO = paddingLeft;
        iP = i26;
        if (s(this.s)) {
            aoVar = this.s;
            if (z3) {
                iP = p(aoVar, iP, iMin2, iArr);
            } else {
                iO = o(aoVar, iO, iMin2, iArr);
            }
        }
        if (s(this.i)) {
            actionMenuView = this.i;
            if (z3) {
                iO = o(actionMenuView, iO, iMin2, iArr);
            } else {
                iP = p(actionMenuView, iP, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iO);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iP));
        iMax = Math.max(iO, currentContentInsetLeft2);
        iMin = Math.min(iP, i26 - currentContentInsetRight2);
        if (s(this.t)) {
            view = this.t;
            if (z3) {
                iMin = p(view, iMin, iMin2, iArr);
            } else {
                iMax = o(view, iMax, iMin2, iArr);
            }
        }
        if (s(this.p)) {
            boVar = this.p;
            if (z3) {
                iMin = p(boVar, iMin, iMin2, iArr);
            } else {
                iMax = o(boVar, iMax, iMin2, iArr);
            }
        }
        zS = s(this.m);
        zS2 = s(this.n);
        if (zS) {
            xa7 xa7Var8 = (xa7) this.m.getLayoutParams();
            measuredHeight = this.m.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) xa7Var8).topMargin + ((ViewGroup.MarginLayoutParams) xa7Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zS2) {
            xa7 xa7Var9 = (xa7) this.n.getLayoutParams();
            measuredHeight = this.n.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) xa7Var9).topMargin + ((ViewGroup.MarginLayoutParams) xa7Var9).bottomMargin + measuredHeight;
        }
        if (zS) {
            if (zS) {
                fpVar = this.m;
            } else {
                fpVar = this.n;
            }
            if (zS2) {
                fpVar2 = this.n;
            } else {
                fpVar2 = this.m;
            }
            xa7Var = (xa7) fpVar.getLayoutParams();
            xa7Var2 = (xa7) fpVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zS) {
            }
            i6 = this.H & Token.ASSIGN_MOD;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) xa7Var).topMargin + this.C;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) xa7Var).topMargin + this.C;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) xa7Var).bottomMargin;
                    i17 = this.D;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) xa7Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) xa7Var2).bottomMargin) - this.D) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.A;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zS) {
                    xa7 xa7Var10 = (xa7) this.m.getLayoutParams();
                    int measuredWidth5 = iMin - this.m.getMeasuredWidth();
                    int measuredHeight4 = this.m.getMeasuredHeight() + paddingTop;
                    this.m.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.B;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) xa7Var10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zS2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((xa7) this.n.getLayoutParams())).topMargin;
                    this.n.layout(iMin - this.n.getMeasuredWidth(), i211, iMin, this.n.getMeasuredHeight() + i211);
                    i13 = iMin - this.B;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.A;
                } else {
                    i8 = 0;
                }
                int i212 = i8 - iArr[0];
                iMax = Math.max(0, i212) + i7;
                iArr[0] = Math.max(0, -i212);
                if (zS) {
                    xa7 xa7Var11 = (xa7) this.m.getLayoutParams();
                    int measuredWidth6 = this.m.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.m.getMeasuredHeight() + paddingTop;
                    this.m.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.B;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) xa7Var11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zS2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((xa7) this.n.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.n.getMeasuredWidth() + iMax;
                    this.n.layout(iMax, i35, measuredWidth7, this.n.getMeasuredHeight() + i35);
                    i10 = measuredWidth7 + this.B;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zS) {
                fpVar = this.m;
            } else {
                fpVar = this.n;
            }
            if (zS2) {
                fpVar2 = this.n;
            } else {
                fpVar2 = this.m;
            }
            xa7Var = (xa7) fpVar.getLayoutParams();
            xa7Var2 = (xa7) fpVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zS) {
            }
            i6 = this.H & Token.ASSIGN_MOD;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) xa7Var).topMargin + this.C;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) xa7Var).topMargin + this.C;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) xa7Var).bottomMargin;
                    i17 = this.D;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) xa7Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) xa7Var2).bottomMargin) - this.D) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.A;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zS) {
                    xa7 xa7Var12 = (xa7) this.m.getLayoutParams();
                    int measuredWidth8 = iMin - this.m.getMeasuredWidth();
                    int measuredHeight6 = this.m.getMeasuredHeight() + paddingTop;
                    this.m.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.B;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) xa7Var12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zS2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((xa7) this.n.getLayoutParams())).topMargin;
                    this.n.layout(iMin - this.n.getMeasuredWidth(), i214, iMin, this.n.getMeasuredHeight() + i214);
                    i13 = iMin - this.B;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.A;
                } else {
                    i8 = 0;
                }
                int i215 = i8 - iArr[0];
                iMax = Math.max(0, i215) + i7;
                iArr[0] = Math.max(0, -i215);
                if (zS) {
                    xa7 xa7Var13 = (xa7) this.m.getLayoutParams();
                    int measuredWidth9 = this.m.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.m.getMeasuredHeight() + paddingTop;
                    this.m.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.B;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) xa7Var13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zS2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((xa7) this.n.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.n.getMeasuredWidth() + iMax;
                    this.n.layout(iMax, i36, measuredWidth10, this.n.getMeasuredHeight() + i36);
                    i10 = measuredWidth10 + this.B;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.O;
        a(arrayList, 3);
        size = arrayList.size();
        iO2 = iMax;
        while (i18 < size) {
            iO2 = o((View) arrayList.get(i18), iO2, iMin2, iArr);
        }
        a(arrayList, 5);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = p((View) arrayList.get(i19), iMin, iMin2, iArr);
        }
        a(arrayList, 1);
        int i37 = iArr[0];
        i20 = iArr[1];
        size3 = arrayList.size();
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view3 = (View) arrayList.get(i22);
            xa7 xa7Var14 = (xa7) view3.getLayoutParams();
            int i38 = i20;
            int i39 = ((ViewGroup.MarginLayoutParams) xa7Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) xa7Var14).rightMargin - i38;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i21 = iMax9;
            i20 = iMax10;
        }
        i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iO2) {
            if (i25 > iMin) {
                iO2 = i24 - (i25 - iMin);
            } else {
                iO2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iO2 = o((View) arrayList.get(i23), iO2, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = up7.a(this);
        int i3 = !zA ? 1 : 0;
        int i4 = 0;
        if (s(this.o)) {
            r(this.o, i, 0, i2, this.z);
            iK = k(this.o) + this.o.getMeasuredWidth();
            iMax = Math.max(0, l(this.o) + this.o.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.o.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (s(this.s)) {
            r(this.s, i, 0, i2, this.z);
            iK = k(this.s) + this.s.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.s) + this.s.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.s.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.Q;
        iArr[zA ? 1 : 0] = iMax4;
        if (s(this.i)) {
            r(this.i, i, iMax3, i2, this.z);
            iK2 = k(this.i) + this.i.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.i) + this.i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.i.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - iK2);
        if (s(this.t)) {
            iMax5 += q(this.t, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.t) + this.t.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.t.getMeasuredState());
        }
        if (s(this.p)) {
            iMax5 += q(this.p, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.p) + this.p.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.p.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (((xa7) childAt.getLayoutParams()).b == 0 && s(childAt)) {
                iMax5 += q(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i6 = iMax5;
        int i7 = this.C + this.D;
        int i8 = this.A + this.B;
        if (s(this.m)) {
            q(this.m, i, i6 + i8, i2, i7, iArr);
            int iK3 = k(this.m) + this.m.getMeasuredWidth();
            iL = l(this.m) + this.m.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.m.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (s(this.n)) {
            iMax2 = Math.max(iMax2, q(this.n, i, i6 + i8, i2, i7 + iL, iArr));
            iL += l(this.n) + this.n.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.n.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i6 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.a0) {
            i4 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            View childAt2 = getChildAt(i9);
            if (s(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i4 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i4);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof za7)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        za7 za7Var = (za7) parcelable;
        super.onRestoreInstanceState(za7Var.i);
        ActionMenuView actionMenuView = this.i;
        t94 t94Var = actionMenuView != null ? actionMenuView.A : null;
        int i = za7Var.n;
        if (i != 0 && this.W != null && t94Var != null && (menuItemFindItem = t94Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (za7Var.o) {
            xd xdVar = this.e0;
            removeCallbacks(xdVar);
            post(xdVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        rz5 rz5Var = this.E;
        boolean z = i == 1;
        if (z == rz5Var.g) {
            return;
        }
        rz5Var.g = z;
        if (!rz5Var.h) {
            rz5Var.a = rz5Var.e;
            rz5Var.b = rz5Var.f;
            return;
        }
        if (z) {
            int i2 = rz5Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = rz5Var.e;
            }
            rz5Var.a = i2;
            int i3 = rz5Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = rz5Var.f;
            }
            rz5Var.b = i3;
            return;
        }
        int i4 = rz5Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = rz5Var.e;
        }
        rz5Var.a = i4;
        int i5 = rz5Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = rz5Var.f;
        }
        rz5Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        x4 x4Var;
        y94 y94Var;
        za7 za7Var = new za7(super.onSaveInstanceState());
        wa7 wa7Var = this.W;
        if (wa7Var != null && (y94Var = wa7Var.m) != null) {
            za7Var.n = y94Var.a;
        }
        ActionMenuView actionMenuView = this.i;
        za7Var.o = (actionMenuView == null || (x4Var = actionMenuView.E) == null || !x4Var.j()) ? false : true;
        return za7Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.M = false;
        }
        if (!this.M) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.M = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.M = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        xa7 xa7Var = (xa7) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) xa7Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) xa7Var).leftMargin);
    }

    public final int q(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void r(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.d0 != z) {
            this.d0 = z;
            t();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        ao aoVar = this.s;
        if (aoVar != null) {
            aoVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.s.setImageDrawable(drawable);
        } else {
            ao aoVar = this.s;
            if (aoVar != null) {
                aoVar.setImageDrawable(this.q);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.a0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.G) {
            this.G = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.F) {
            this.F = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        bo boVar = this.p;
        if (drawable != null) {
            if (boVar == null) {
                boVar = new bo(getContext(), null, 0);
                this.p = boVar;
            }
            if (!n(boVar)) {
                b(this.p, true);
            }
        } else if (boVar != null && n(boVar)) {
            removeView(this.p);
            this.P.remove(this.p);
        }
        bo boVar2 = this.p;
        if (boVar2 != null) {
            boVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.p == null) {
            this.p = new bo(getContext(), null, 0);
        }
        bo boVar = this.p;
        if (boVar != null) {
            boVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ao aoVar = this.o;
        if (aoVar != null) {
            aoVar.setContentDescription(charSequence);
            db7.a(this.o, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.o)) {
                b(this.o, true);
            }
        } else {
            ao aoVar = this.o;
            if (aoVar != null && n(aoVar)) {
                removeView(this.o);
                this.P.remove(this.o);
            }
        }
        ao aoVar2 = this.o;
        if (aoVar2 != null) {
            aoVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.o.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(ya7 ya7Var) {
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.i.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.v != i) {
            this.v = i;
            if (i == 0) {
                this.u = getContext();
            } else {
                this.u = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        fp fpVar = this.n;
        if (!zIsEmpty) {
            if (fpVar == null) {
                Context context = getContext();
                fp fpVar2 = new fp(context, null);
                this.n = fpVar2;
                fpVar2.setSingleLine();
                this.n.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.x;
                if (i != 0) {
                    this.n.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.L;
                if (colorStateList != null) {
                    this.n.setTextColor(colorStateList);
                }
            }
            if (!n(this.n)) {
                b(this.n, true);
            }
        } else if (fpVar != null && n(fpVar)) {
            removeView(this.n);
            this.P.remove(this.n);
        }
        fp fpVar3 = this.n;
        if (fpVar3 != null) {
            fpVar3.setText(charSequence);
        }
        this.J = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.L = colorStateList;
        fp fpVar = this.n;
        if (fpVar != null) {
            fpVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        fp fpVar = this.m;
        if (!zIsEmpty) {
            if (fpVar == null) {
                Context context = getContext();
                fp fpVar2 = new fp(context, null);
                this.m = fpVar2;
                fpVar2.setSingleLine();
                this.m.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.w;
                if (i != 0) {
                    this.m.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.K;
                if (colorStateList != null) {
                    this.m.setTextColor(colorStateList);
                }
            }
            if (!n(this.m)) {
                b(this.m, true);
            }
        } else if (fpVar != null && n(fpVar)) {
            removeView(this.m);
            this.P.remove(this.m);
        }
        fp fpVar3 = this.m;
        if (fpVar3 != null) {
            fpVar3.setText(charSequence);
        }
        this.I = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.D = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.B = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.A = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.C = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.K = colorStateList;
        fp fpVar = this.m;
        if (fpVar != null) {
            fpVar.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public final void t() {
        boolean z;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = va7.a(this);
            wa7 wa7Var = this.W;
            byte b = 0;
            if (wa7Var == null || wa7Var.m == null || onBackInvokedDispatcherA == null) {
                z = false;
            } else {
                WeakHashMap weakHashMap = vo7.a;
                if (isAttachedToWindow() && this.d0) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z || this.c0 != null) {
                if (z || (onBackInvokedDispatcher = this.c0) == null) {
                    return;
                }
                va7.d(onBackInvokedDispatcher, this.b0);
                this.c0 = null;
                return;
            }
            OnBackInvokedCallback onBackInvokedCallbackB = this.b0;
            if (onBackInvokedCallbackB == null) {
                onBackInvokedCallbackB = va7.b(new ta7(this, b));
                this.b0 = onBackInvokedCallbackB;
            }
            va7.c(onBackInvokedDispatcherA, onBackInvokedCallbackB);
            this.c0 = onBackInvokedDispatcherA;
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(l5.A(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(l5.A(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(l5.A(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
